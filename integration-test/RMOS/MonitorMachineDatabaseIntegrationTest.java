package RMOS;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.HashMap;
import org.junit.jupiter.api.*;
import RCM.RCM;
import RMOS.MonitorMachine.MonitorMachinePresenter;
import RMOS.MonitorMachine.MonitorMachineView;
import sun.misc.Unsafe;

class MonitorMachineDatabaseIntegrationTest {

    private static final int TEST_MACHINE_ID = 1; // Ensure Machine_Id = 1 exists in your rcm table
    private MonitorMachinePresenter presenter;
    private RCM originalMachineState;

    @SuppressWarnings("restriction")
    private MonitorMachineView createStubMonitorView(int machineId) throws Exception {
        Field f = Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        Unsafe unsafe = (Unsafe) f.get(null);
        MonitorMachineView view = (MonitorMachineView) unsafe.allocateInstance(MonitorMachineView.class);

        Field idField = MonitorMachineView.class.getDeclaredField("machineId");
        idField.setAccessible(true);
        idField.set(view, String.valueOf(machineId));

        return view;
    }



    @BeforeAll
    static void verifyDatabaseConnection() {
        try (Connection conn = DriverManager.getConnection(
                DatabaseConfig.URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD)) {
            assertNotNull(conn, "Database connection must succeed for integration tests");
        } catch (Exception e) {
            Assumptions.abort("Skipping DB integration tests: MySQL server not reachable (" + e.getMessage() + ")");
        }
    }

    @BeforeEach
    void setUp() throws Exception {
        MonitorMachineView stubView = createStubMonitorView(TEST_MACHINE_ID);
        presenter = new MonitorMachinePresenter(stubView);

        // Snapshot current DB row so we can restore it after testing
        originalMachineState = presenter.fetchMachineDetails();
        Assumptions.assumeTrue(originalMachineState != null,
                "Skipping test: Machine_Id " + TEST_MACHINE_ID + " not found in database");
    }

    @AfterEach
    void tearDown() {
        if (originalMachineState != null && presenter != null) {
            presenter.saveToDatabase(originalMachineState);
        }
    }

    @Test
    void testSaveAndFetchMachineDetailsRoundTrip() {
        // 1. Modify machine rates, capacity, and balance in memory
        RCM updatedMachine = new RCM();
        updatedMachine.setMachineId(TEST_MACHINE_ID);
        updatedMachine.setLocation(originalMachineState.getLocation());
        updatedMachine.setMoneyBalance(325.50);
        updatedMachine.getBin().setCapacityInWeight(150.0);
        updatedMachine.getBin().setUsedCapacityInWeight(42.5);
        updatedMachine.getBin().setLastEmptyDateTime("2026-12-09 18:00:00");

        HashMap<String, Double> newRates = new HashMap<>();
        newRates.put("Aluminum", 1.25);
        newRates.put("Glass", 0.60);
        updatedMachine.setAcceptedMaterials(newRates);

        // 2. Persist changes to MySQL via MonitorMachinePresenter
        presenter.saveToDatabase(updatedMachine);

        // 3. Re-fetch directly from MySQL and verify every field round-tripped accurately
        RCM fetchedFromDb = presenter.fetchMachineDetails();

        assertNotNull(fetchedFromDb);
        assertEquals(TEST_MACHINE_ID, fetchedFromDb.getMachineId());
        assertEquals(325.50, fetchedFromDb.getMoneyBalance(), 0.001);
        assertEquals(150.0, fetchedFromDb.getBin().getCapacityInWeight(), 0.001);
        assertEquals(42.5, fetchedFromDb.getBin().getUsedCapacityInWeight(), 0.001);
        assertEquals("2026-12-09 18:00:00", fetchedFromDb.getBin().getLastEmptyDateTime());
        assertNotNull(fetchedFromDb.getAcceptedMaterials());
        assertEquals(1.25, fetchedFromDb.getAcceptedMaterials().get("Aluminum"), 0.001);
        assertEquals(0.60, fetchedFromDb.getAcceptedMaterials().get("Glass"), 0.001);
    }
}
