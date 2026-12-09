package RCM;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import javax.swing.JRadioButtonMenuItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import RCM.Billing.Bill;
import sun.misc.Unsafe;

class PaymentProcessTemplateTest {

    private static class TestPaymentProcessor extends PaymentProcessTemplate {
        boolean moneyDispensed = false;

        @Override
        public void dispenseMoney() {
            moneyDispensed = true;
        }
    }

    private TestPaymentProcessor processor;
    private RCM machine;
    private Bill bill;

    @SuppressWarnings("restriction")
    private RCMView createStubRCMView() throws Exception {
        Field f = Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        Unsafe unsafe = (Unsafe) f.get(null);
        return (RCMView) unsafe.allocateInstance(RCMView.class);
    }

    @BeforeEach
    void setUp() throws Exception {
        processor = new TestPaymentProcessor();
        processor.view = createStubRCMView();
        processor.view.chkCash = new JRadioButtonMenuItem();

        machine = new RCM();
        machine.setMachineId(1);
        machine.setMoneyBalance(100.0);
        machine.getBin().setCapacityInWeight(50.0);
        machine.getBin().setUsedCapacityInWeight(10.0);

        bill = new Bill();
        bill.setTotalAmount(25.0);
        bill.setTotalWeight(15.0);
        machine.setCurrentBill(bill);

        processor.view.rcmMachine = machine;
    }

    @Test
    void testUpdateRCMWeightIncreasesUsedCapacityAndReturnsFalseWhenNotFull() {
        boolean isFull = processor.updateRCMWeight();

        assertEquals(25.0, machine.getBin().getUsedCapacityInWeight(), 0.001);
        assertFalse(isFull, "Bin should not be reported full at 25.0 / 50.0");
    }

    @Test
    void testUpdateRCMWeightReturnsTrueWhenExactCapacityReached() {
        bill.setTotalWeight(40.0); // 10.0 + 40.0 = 50.0
        boolean isFull = processor.updateRCMWeight();

        assertEquals(50.0, machine.getBin().getUsedCapacityInWeight(), 0.001);
        assertTrue(isFull, "Bin should be reported full when used capacity equals max capacity");
    }

    @Test
    void testUpdateRCMWeightWhenExceedingCapacity() {
        bill.setTotalWeight(45.0); // 10.0 + 45.0 = 55.0 (Overflow)
        boolean isFull = processor.updateRCMWeight();

        assertTrue(machine.getBin().getUsedCapacityInWeight() > machine.getBin().getCapacityInWeight());
        assertTrue(isFull, "Bin should be reported full when used weight exceeds max capacity");
    }

    @Test
    void testUpdateRCMAmountDeductsCashBalanceWhenSelected() {
        processor.view.chkCash.setSelected(true);
        boolean isOutOfBalance = processor.updateRCMAmount();

        assertEquals(75.0, machine.getMoneyBalance(), 0.001, "Balance should decrease from 100.0 to 75.0");
        assertFalse(isOutOfBalance, "Should return false while remaining balance > 0");
    }

    @Test
    void testUpdateRCMAmountReturnsTrueWhenBalanceHitsZero() {
        processor.view.chkCash.setSelected(true);
        bill.setTotalAmount(100.0);

        boolean isOutOfBalance = processor.updateRCMAmount();

        assertEquals(0.0, machine.getMoneyBalance(), 0.001);
        assertTrue(isOutOfBalance, "Should return true when remaining balance reaches 0");
    }

    @Test
    void testUpdateRCMAmountWhenInsufficientCashBalance() {
        processor.view.chkCash.setSelected(true);
        bill.setTotalAmount(120.0);

        boolean isOutOfBalance = processor.updateRCMAmount();

        assertEquals(100.0, machine.getMoneyBalance(), 0.001,
                "Cash balance should not be deducted when funds are insufficient");
        assertTrue(isOutOfBalance, "Should return true to indicate insufficient cash balance");
    }

    @Test
    void testUpdateRCMAmountDoesNotDeductWhenCashNotSelected() {
        processor.view.chkCash.setSelected(false);
        boolean result = processor.updateRCMAmount();

        assertEquals(100.0, machine.getMoneyBalance(), 0.001, "Cash balance should remain untouched for coupon payout");
        assertTrue(result);
    }
}
