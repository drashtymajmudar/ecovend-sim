package RCM.Billing;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.HashMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import RCM.MaterialWeight;
import RCM.RCM;
import RCM.Transaction;

class StandardBillBuilderTest {

    private StandardBillBuilder builder;
    private RCM rcm;

    private MaterialWeight createMaterialWeight(String material, double weight) {
        MaterialWeight mw = new MaterialWeight();
        mw.setInsertedMaterial(material);
        mw.setWeight(weight);
        return mw;
    }

    @BeforeEach
    void setUp() {
        builder = new StandardBillBuilder();
        rcm = new RCM();

        HashMap<String, Double> rates = new HashMap<>();
        rates.put("Aluminum", 1.50); // $1.50 per unit weight
        rates.put("Glass", 0.75);    // $0.75 per unit weight
        rcm.setAcceptedMaterials(rates);
    }

    @Test
    void testGetBillCalculatesAmountWeightAndMaterials() {
        ArrayList<MaterialWeight> items = new ArrayList<>();
        items.add(createMaterialWeight("Aluminum", 2.0)); // 2.0 * 1.50 = 3.00
        items.add(createMaterialWeight("Glass", 4.0));    // 4.0 * 0.75 = 3.00

        Transaction transaction = new Transaction();
        transaction.setInsertedMaterialWeights(items);

        Bill result = builder.getBill(rcm, transaction);

        assertNotNull(result);
        assertEquals(6.00, result.getTotalAmount(), 0.001, "Total amount should be 6.00");
        assertEquals(6.00, result.getTotalWeight(), 0.001, "Total weight should be 6.00");
        assertEquals(2, result.getMaterialsInserted().size());
        assertTrue(result.getMaterialsInserted().contains("Aluminum"));
        assertTrue(result.getMaterialsInserted().contains("Glass"));
        assertNotNull(result.getDate(), "Bill date should be populated");
        assertFalse(result.getDate().isEmpty(), "Bill date should not be empty");
    }

    @Test
    void testGetBillIgnoresUnacceptedMaterials() {
        ArrayList<MaterialWeight> items = new ArrayList<>();
        items.add(createMaterialWeight("Aluminum", 2.0)); // Accepted: 3.00
        items.add(createMaterialWeight("Cardboard", 5.0)); // Not in RCM acceptedMaterials

        Transaction transaction = new Transaction();
        transaction.setInsertedMaterialWeights(items);

        Bill result = builder.getBill(rcm, transaction);

        assertEquals(3.00, result.getTotalAmount(), 0.001, "Unaccepted materials should not add to cost");
        assertEquals(2.00, result.getTotalWeight(), 0.001, "Unaccepted materials should not add to weight");
        assertEquals(1, result.getMaterialsInserted().size());
        assertFalse(result.getMaterialsInserted().contains("Cardboard"));
    }

    @Test
    void testGetBillHandlesNullTransactionSafely() {
        Bill result = builder.getBill(rcm, null);

        assertNotNull(result);
        assertEquals(0.0, result.getTotalAmount(), 0.001);
        assertEquals(0.0, result.getTotalWeight(), 0.001);
        assertTrue(result.getMaterialsInserted().isEmpty());
    }
}
