package RMOS.AddMachine;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import RMOS.RMOSGuiFactory;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class AddMachineView extends RMOSGuiFactory {

	private JPanel pnlAddMachine;
	private JTextField txtLocation;
	

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddMachineView frame = new AddMachineView();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public AddMachineView() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(null);
		
		JLabel lblRMOS = new JLabel("RMOS");
		lblRMOS.setBounds(214, 10, 45, 13);
		getContentPane().add(lblRMOS);
		
		JLabel lblAddMachine = new JLabel("Add Machine");
		lblAddMachine.setBounds(198, 33, 100, 13);
		getContentPane().add(lblAddMachine);
		
		JLabel lblLocation = new JLabel("Enter location:");
		lblLocation.setBounds(26, 55, 100, 13);
		getContentPane().add(lblLocation);
		
		txtLocation = new JTextField();
		txtLocation.setBounds(150, 52, 96, 19);
		getContentPane().add(txtLocation);
		txtLocation.setColumns(10);
		
		
		
		
		
		
		
	}
}
