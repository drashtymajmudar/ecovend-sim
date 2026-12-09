package RMOS.MonitorMachine;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MonitorMachinePresenterTest {

    private MonitorMachinePresenter presenter;

    @BeforeEach
    void setUp() {
        presenter = new MonitorMachinePresenter(null);
    }

    @Test
    void testGetMaterialsMenuReturnsPopulatedMap() {
        HashMap<String, Double> menu = presenter.getMaterialsMenu();
        assertNotNull(menu, "Materials menu should not be null");
        assertFalse(menu.isEmpty(), "Materials menu should contain default recyclable materials");
    }

    @Test
    @SuppressWarnings("unchecked")
    void testConvertStringToListParsesSerializedMaterials() throws Exception {
        Method method = MonitorMachinePresenter.class.getDeclaredMethod("convertStringToList", String.class);
        method.setAccessible(true);

        HashMap<String, Double> parsed = (HashMap<String, Double>) method.invoke(presenter, "Aluminum:0.5,Plastic:0.25");

        assertNotNull(parsed);
        assertEquals(2, parsed.size());
        assertEquals(0.5, parsed.get("Aluminum"), 0.001);
        assertEquals(0.25, parsed.get("Plastic"), 0.001);
    }

    @Test
    @SuppressWarnings("unchecked")
    void testConvertStringToListReturnsNullOnEmptyString() throws Exception {
        Method method = MonitorMachinePresenter.class.getDeclaredMethod("convertStringToList", String.class);
        method.setAccessible(true);

        HashMap<String, Double> parsed = (HashMap<String, Double>) method.invoke(presenter, "");
        assertNull(parsed, "Empty input string should return null map");
    }

    @Test
    void testConvertListToStringFormatsMapCorrectly() throws Exception {
        Method method = MonitorMachinePresenter.class.getDeclaredMethod("convertListToString", HashMap.class);
        method.setAccessible(true);

        HashMap<String, Double> map = new HashMap<>();
        map.put("Glass", 0.30);

        String result = (String) method.invoke(presenter, map);
        assertEquals("Glass:0.3", result);
    }
}
