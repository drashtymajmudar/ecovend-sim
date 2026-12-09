package RCM;

import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import RCM.Billing.Bill;
import RCM.EmptyBin.MachineBin;

class RCMTest {

    private RCM rcm;

    @BeforeEach
    void setUp() {
        rcm = new RCM();
    }

    @Test
    void testDefaultConstructorInitializesBin() {
        assertNotNull(rcm.getBin(), "Default constructor should initialize a non-null MachineBin");
    }

    @Test
    void testSetAndGetMachineId() {
        rcm.setMachineId(101);
        assertEquals(101, rcm.getMachineId());
    }

    @Test
    void testSetLocationValidAndInvalidValues() {
        rcm.setLocation("Main Campus Plaza");
        assertEquals("Main Campus Plaza", rcm.getLocation());

        // Null or empty string should not overwrite a valid location
        rcm.setLocation(null);
        assertEquals("Main Campus Plaza", rcm.getLocation(), "Null location should be ignored");

        rcm.setLocation("");
        assertEquals("Main Campus Plaza", rcm.getLocation(), "Empty location should be ignored");
    }

    @Test
    void testSetAndGetMoneyBalance() {
        rcm.setMoneyBalance(250.75);
        assertEquals(250.75, rcm.getMoneyBalance(), 0.001);
    }

    @Test
    void testSetAndGetAcceptedMaterials() {
        HashMap<String, Double> materials = new HashMap<>();
        materials.put("Aluminum", 0.50);
        materials.put("Plastic", 0.25);

        rcm.setAcceptedMaterials(materials);
        assertEquals(2, rcm.getAcceptedMaterials().size());
        assertEquals(0.50, rcm.getAcceptedMaterials().get("Aluminum"), 0.001);
    }

    @Test
    void testSetAndGetCurrentBillAndBin() {
        Bill bill = new Bill();
        MachineBin customBin = new MachineBin();
        
        rcm.setCurrentBill(bill);
        rcm.setBin(customBin);

        assertSame(bill, rcm.getCurrentBill());
        assertSame(customBin, rcm.getBin());
    }
}
