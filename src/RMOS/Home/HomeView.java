package RMOS.Home;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import RMOS.RMOSGuiFactory;
import RMOS.RMOSViews;
import RMOS.AddMachine.AddMachineView;
import RMOS.Login.LoginPresenter;

public class HomeView extends RMOSGuiFactory {

	private JPanel pnlHome;
	private JLabel lblRMOS;
	private JLabel lblNewLabel;
	private JButton btnAdd;
	private JLabel lblNewLabel_1;
	private JButton btnMonitor;
	private HomePresenter presenter;
	
	public void createView()
	{
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		pnlHome = new JPanel();
		pnlHome.setLayout(null);
		lblRMOS = new JLabel("RMOS");
		lblRMOS.setBounds(214, 10, 45, 13);
		
		lblNewLabel = new JLabel("Add a new machine: ");
		lblNewLabel.setBounds(36, 70, 150, 13);
		
		btnAdd = new JButton("Add Machine");
		btnAdd.setBounds(196, 66, 120, 21);
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setRMOSView(RMOSViews.AddMachine);
			}
		});
		
		lblNewLabel_1 = new JLabel("Monitor existing machine:");
		lblNewLabel_1.setBounds(36, 121, 200, 13);
		
		btnMonitor = new JButton("Monitor Machine");
		btnMonitor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setRMOSView(RMOSViews.MonitorMachine);
				
			}
		});
		btnMonitor.setBounds(196, 117, 150, 21);
		
		this.add(pnlHome);
		pnlHome.add(lblRMOS);
		pnlHome.add(lblNewLabel);
		pnlHome.add(btnAdd);
		pnlHome.add(lblNewLabel_1);
		pnlHome.add(btnMonitor);
	    this.setVisible(true);
		

	}
	public HomeView() {
		createView();
		presenter = new HomePresenter(this);
	}
	
	
public void setRMOSView(RMOSViews vw) {
		
	RMOSGuiFactory view1=null;
		if(vw==RMOSViews.AddMachine)
		{
			view1=new AddMachineView();
			
		}
		else if(vw==RMOSViews.MonitorMachine)
		{
			//view1=new RMOSMonitorView();
			
		}
		dispose();
	}

}
