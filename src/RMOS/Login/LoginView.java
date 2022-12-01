package RMOS.Login;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import RMOS.Credentials;
import RMOS.RMOSGuiFactory;
import RMOS.RMOSViews;
import RMOS.SessionCaretaker;
import RMOS.SessionOriginator;
import RMOS.Home.HomeView;


public class LoginView extends RMOSGuiFactory {

	private JPanel pnlLogin;
	private JLabel lblUser;
	private JLabel lblPswd;
	private JTextField txtUser;
	private JTextField txtPswd;
	private JButton btnLogin;
	private LoginPresenter presenter;
	private JLabel lblSuccess;
	

	public void createView() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);

		pnlLogin = new JPanel();
		pnlLogin.setLayout(null);

		lblUser = new JLabel("User");
		lblUser.setBounds(10, 20, 80, 25);

		txtUser = new JTextField();
		txtUser.setBounds(100, 20, 165, 25);

		lblPswd = new JLabel("Password");
		lblPswd.setBounds(10, 50, 80, 25);

		txtPswd = new JPasswordField();
		txtPswd.setBounds(100, 50, 165, 25);

		btnLogin = new JButton("Login");
		btnLogin.setBounds(10,80,80,25);

		lblSuccess = new JLabel("");
		lblSuccess.setBounds(10, 110, 150, 25);

		btnLogin.addActionListener((ActionEvent e) -> {
			if(!txtUser.getText().equals("") && !txtPswd.getText().equals(""))
			{
				LoginModel model= new LoginModel(txtUser.getText(),txtPswd.getText());
				if(!presenter.login(model))
				{
					lblSuccess.setText("Login Unsuccessful");
				}
				else
				{		 

					createRMOSView(RMOSViews.Home);	
				}
			}
			else
			{
				lblSuccess.setText("Login Unsuccessful");
			}
		});	

		getContentPane().add(pnlLogin);
		pnlLogin.add(lblUser);
		pnlLogin.add(txtUser);
		pnlLogin.add(lblPswd);
		pnlLogin.add(txtPswd);
		pnlLogin.add(btnLogin);
		pnlLogin.add(lblSuccess);
		this.setVisible(true);

	}


	public LoginView() {

		createView();
		presenter = new LoginPresenter(this);
	}

	private void setSession()
	{
		RMOSGuiFactory.sessionOriginator = new SessionOriginator();
		RMOSGuiFactory.sessionCaretakerObj = new SessionCaretaker();
		sessionOriginator.setCredential(new Credentials("",""));
		RMOSGuiFactory.sessionCaretakerObj.add(RMOSGuiFactory.sessionOriginator.saveStateToMemento());
	}
}
