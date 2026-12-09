package RCM;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.JRadioButtonMenuItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import RCM.Billing.Bill;
import RCM.Billing.StandardBillBuilder;
import sun.misc.Unsafe;

class RCMTransactionIntegrationTest {

    // Test subclass that exercises real weight/amount updates while skipping live DB writes
    private static class InMemoryPaymentProcessor extends PaymentProcessTemplate {
        boolean dispensed = false;

        @Override
        public void dispenseMoney() {
            dispensed = true;
        }

        public void processInMemoryTransaction() {
            updateRCMAmount();
            updateRCMWeight();
            dispenseMoney();
        }
    }

    private RCM rcm;
    private StandardBillBuilder billBuilder;
    private InMemoryPaymentProcessor paymentProcessor;

    @SuppressWarnings("restriction")
    private RCMView createStubRCMView() throws Exception {
        Field f = Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        Unsafe unsafe = (Unsafe) f.get(null);
        return (RCMView) unsafe.allocateInstance(RCMView.class);
    }

    @BeforeEach
    void setUp() throws Exception {
        rcm = new RCM();
        rcm.setMachineId(101);
        rcm.setLocation("Ottawa Central Station");
        rcm.setMoneyBalance(50.00);
        rcm.getBin().setCapacityInWeight(20.0);
        rcm.getBin().setUsedCapacityInWeight(5.0);

        HashMap<String, Double> acceptedMaterials = new HashMap<>();
        acceptedMaterials.put("Aluminum", 1.50);
        acceptedMaterials.put("Plastic", 0.50);
        rcm.setAcceptedMaterials(acceptedMaterials);

        billBuilder = new StandardBillBuilder();

        paymentProcessor = new InMemoryPaymentProcessor();
        paymentProcessor.view = createStubRCMView();
        paymentProcessor.view.chkCash = new JRadioButtonMenuItem();
        paymentProcessor.view.rcmMachine = rcm;
    }

    @Test
    void testEndToEndCashTransactionUpdatesBillBinAndBalance() {
        // 1. Simulate customer inserting mixed accepted and unaccepted items
        ArrayList<MaterialWeight> items = new ArrayList<>();

        MaterialWeight aluminum = new MaterialWeight();
        aluminum.setInsertedMaterial("Aluminum");
        aluminum.setWeight(4.0); // 4.0 * $1.50 = $6.00
        items.add(aluminum);

        MaterialWeight plastic = new MaterialWeight();
        plastic.setInsertedMaterial("Plastic");
        plastic.setWeight(6.0); // 6.0 * $0.50 = $3.00
        items.add(plastic);

        MaterialWeight wood = new MaterialWeight();
        wood.setInsertedMaterial("Wood"); // Unaccepted -> ignored
        wood.setWeight(10.0);
        items.add(wood);

        Transaction transaction = new Transaction();
        transaction.setInsertedMaterialWeights(items);

        // 2. Build itemized bill and attach to RCM
        Bill generatedBill = billBuilder.getBill(rcm, transaction);
        rcm.setCurrentBill(generatedBill);

        // 3. Execute cash payment pipeline
        paymentProcessor.view.chkCash.setSelected(true);
        paymentProcessor.processInMemoryTransaction();

        // 4. Verify cross-component state updates
        assertEquals(9.00, rcm.getCurrentBill().getTotalAmount(), 0.001, "Bill total should be $9.00");
        assertEquals(10.0, rcm.getCurrentBill().getTotalWeight(), 0.001, "Bill weight should be 10.0 (Wood excluded)");
        assertEquals(41.00, rcm.getMoneyBalance(), 0.001, "Machine cash balance should decrease from $50.00 to $41.00");
        assertEquals(15.0, rcm.getBin().getUsedCapacityInWeight(), 0.001, "Bin weight should increase from 5.0 to 15.0");
        assertTrue(paymentProcessor.dispensed, "Cash dispense hook should execute");
    }

    @Test
    void testEndToEndTransactionTriggeringBinFullThreshold() {
        ArrayList<MaterialWeight> items = new ArrayList<>();
        MaterialWeight aluminum = new MaterialWeight();
        aluminum.setInsertedMaterial("Aluminum");
        aluminum.setWeight(15.0); // 5.0 existing + 15.0 = 20.0 (hits max capacity)
        items.add(aluminum);

        Transaction transaction = new Transaction();
        transaction.setInsertedMaterialWeights(items);

        Bill generatedBill = billBuilder.getBill(rcm, transaction);
        rcm.setCurrentBill(generatedBill);

        paymentProcessor.view.chkCash.setSelected(false); // Coupon payout
        boolean isBinFull = paymentProcessor.updateRCMWeight();

        assertTrue(isBinFull, "Bin should report full at 20.0 / 20.0 capacity");
        assertEquals(50.00, rcm.getMoneyBalance(), 0.001, "Coupon payout should preserve cash balance");
    }
}
