package RCM;

import java.util.ArrayList;
import java.util.HashMap;


public class RecyclableMaterialsDatabase implements IRCMMaterials {

	@Override
	public HashMap<String,Double> getMaterialsMenu() {
		HashMap<String,Double> materialsMenu = new HashMap<String,Double>();
		materialsMenu.put("Glass",1.0);
		materialsMenu.put("Metal",2.0);
		materialsMenu.put("Plastic",3.0);
		materialsMenu.put("Paper",1.0);
		materialsMenu.put("Cardboard",1.0);
		return materialsMenu;
	}

}
