package ecoRe;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import Login.LoginPresenter;
import Login.LoginView;

public class ApplicationDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SwingUtilities.invokeLater(()->{
			LoginView view = new LoginView();
			view.setPresenter(new LoginPresenter(view));
			
		});
			

	}

}
