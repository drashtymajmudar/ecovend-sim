package ecoRe;

import javax.swing.SwingUtilities;

import RCM.RCMView;
import RMOS.RMOSGuiFactory;
import RMOS.Login.LoginView;

public class ApplicationDriver {

	public static void main(String[] args) {
		
		SwingUtilities.invokeLater(()->{
			RMOSGuiFactory view = new LoginView();
			view.setVisible(true);
			
		//	RCMView v = new RCMView();
		//	v.setVisible(true);
		});
	}
	
}
