package RMOS.Home;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import RMOS.Credentials;
import RMOS.RMOSGuiFactory;
import RMOS.RMOSViews;
import RMOS.SessionCaretaker;
import RMOS.SessionOriginator;
import RMOS.AddMachine.AddMachineView;
import RMOS.Login.LoginPresenter;
import RMOS.Login.LoginView;
import RMOS.SelectMachine.SelectMachineView;
import RMOS.ViewStatistics.ViewStatisticsView;

public class HomeView extends RMOSGuiFactory {

	private JPanel pnlHome;
	private JLabel lblRMOS;
	private JLabel lblNewLabel;
	private AbstractButton btnAdd;
	private AbstractButton btnViewStats;
	private JLabel lblMonitor;
	private AbstractButton btnMonitor;
	private HomePresenter presenter;
	private JMenu menu;
	private AbstractButton logoutBtn;
	private JMenuBar mb;
	
	public void createView()
	{
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		pnlHome = new JPanel();
		pnlHome.setLayout(null);
		
		menu=new JMenu("Menu");
		mb=new JMenuBar(); 
		
		logoutBtn=new JMenuItem("Logout");
		logoutBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clearSession();
				createRMOSView(RMOSViews.Login);
			}

		});
		menu.add(logoutBtn);
		mb.add(menu);  
		this.setJMenuBar(mb);
		
		lblRMOS = new JLabel("RMOS");
		lblRMOS.setBounds(214, 10, 45, 13);
		
		lblNewLabel = new JLabel("Add a new machine: ");
		lblNewLabel.setBounds(36, 70, 150, 13);
		
		btnAdd = new JButton("Add Machine");
		btnAdd.setBounds(196, 66, 120, 21);
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.AddMachine);
			}
		});
		
		lblMonitor = new JLabel("Monitor existing machine:");
		lblMonitor.setBounds(36, 121, 200, 13);
		
		btnMonitor = new JButton("Monitor Machine");
		btnMonitor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.SelectMachine);
			}
		});
		btnMonitor.setBounds(196, 117, 150, 21);
		getContentPane().add(pnlHome);
		pnlHome.add(lblRMOS);
		pnlHome.add(lblNewLabel);
		pnlHome.add(btnAdd);
		pnlHome.add(lblMonitor);
		pnlHome.add(btnMonitor);
		
		btnViewStats = new JButton("View Statistics (table)");
		btnViewStats.setBounds(196, 196, 189, 21);
		pnlHome.add(btnViewStats);
		btnViewStats.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.ViewStatsTable);
			}
		});
		
		JLabel lblViewStatistics = new JLabel("View existing statistics");
		lblViewStatistics.setBounds(36, 170, 200, 13);
		pnlHome.add(lblViewStatistics);
		
		JButton btnViewStats_1 = new JButton("View Statistics (graph)");
		btnViewStats_1.setBounds(196, 166, 189, 21);
		btnViewStats_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.ViewStatsGraph);
			}
		});
		pnlHome.add(btnViewStats_1);
	    this.setVisible(true);
		
	}
	
	public HomeView() {
		createView();
		presenter = new HomePresenter(this);
	}
	
	public void clearSession()
	{
		RMOSGuiFactory.sessionOriginator = new SessionOriginator();
		RMOSGuiFactory.sessionCaretakerObj = new SessionCaretaker();
		sessionOriginator.setCredential(new Credentials("",""));
		RMOSGuiFactory.sessionCaretakerObj.add(RMOSGuiFactory.sessionOriginator.saveStateToMemento());
	}
}
