package ecoRe;

import javax.swing.SwingUtilities;

import RCM.RCMView;
import RMOS.RMOSGuiFactory;
import RMOS.RMOSViews;
import RMOS.Login.LoginView;

public class ApplicationDriver {

	public static void main(String[] args) {
		
		SwingUtilities.invokeLater(()->{
			RMOSGuiFactory.createRMOSView(RMOSViews.Login);
			RMOSGuiFactory.instance().setVisible(true);
	
		});
	}
	
}
