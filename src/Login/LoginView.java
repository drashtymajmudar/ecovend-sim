package Login;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class LoginView {

	private JFrame frame;
	private JPanel panel;
	private JLabel lblUser;
	private JLabel lblPswd;
	private JTextField txtUser;
	private JTextField txtPswd;
	private JButton btnLogin;
	private LoginPresenter presenter;
	private JLabel lblSuccess;
	
	public LoginView()
	{
		createUI();
	}

	private void createUI() {
		// TODO Auto-generated method stub
		
		frame = new JFrame();
		panel = new JPanel();
		
		frame.setSize(500,500);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		panel.setLayout(null);
		
		lblUser = new JLabel("User");
		lblUser.setBounds(10, 20, 80, 25);
		
		txtUser = new JTextField();
		txtUser.setBounds(100, 20, 165, 25);

		lblPswd = new JLabel("Password");
		lblPswd.setBounds(10, 50, 80, 25);
		
		txtPswd = new JTextField();
		txtPswd.setBounds(100, 50, 165, 25);
		
		btnLogin = new JButton("Login");
		btnLogin.setBounds(10,80,80,25);
		
		lblSuccess = new JLabel("");
		lblSuccess.setBounds(10, 110, 110, 25);
		
		btnLogin.addActionListener((ActionEvent e) -> {
			LoginModel model= new LoginModel(txtUser.getText(),txtPswd.getText());
			if(!presenter.login(model))
			{
				lblSuccess.setText("Login Unsuccessful");
			}
			else
			{
				lblSuccess.setText("Login Successful");
			}
			
		});
						
		frame.add(panel);
		panel.add(lblUser);
		panel.add(txtUser);
		panel.add(lblPswd);
		panel.add(txtPswd);
		panel.add(btnLogin);
		panel.add(lblSuccess);
		frame.setVisible(true);
	}
	
	public void setPresenter(LoginPresenter presenter)
	{
		this.presenter=presenter;
	}
		
}



