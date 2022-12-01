package RMOS.SelectMachine;

import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import RCM.RCM;
import RCM.RCMPresenter;
import RCM.RCMState;
import RCM.RCMView;
import RMOS.Credentials;
import RMOS.RMOSGuiFactory;
import RMOS.RMOSViews;
import RMOS.SessionCaretaker;
import RMOS.SessionOriginator;
import RMOS.MonitorMachine.MonitorMachineView;

import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import javax.swing.JRadioButtonMenuItem;

public class SelectMachineView extends RMOSGuiFactory {

	SelectMachinePresenter presenter;
	JRadioButtonMenuItem[] radioButtonItems;
	JPanel contentPane;
	ButtonGroup bg;
	int checkBoxY;
	JMenu menu;
	AbstractButton[] btn;
	JMenuBar mb;
	
	public SelectMachineView() {
		
		createView();
	}
	
	private void createView() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 400);
		contentPane = new JPanel();
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		createMenu();
		
		JLabel lblRMOS = new JLabel("RMOS");
		lblRMOS.setBounds(185, 10, 45, 13);
		contentPane.add(lblRMOS);
		
		JLabel lblSelectMachine = new JLabel("SELECT MACHINE");
		lblSelectMachine.setBounds(159, 33, 200, 13);
		contentPane.add(lblSelectMachine);
		
		presenter=new SelectMachinePresenter(this);
		
		createRCMList();
		JButton btnDone = new JButton("Done");
		btnDone.setBounds(172, 297, 85, 21);
		contentPane.add(btnDone);
		btnDone.addActionListener((ActionEvent e) -> 
		{
			RMOSGuiFactory.id = bg.getSelection().getActionCommand().split("-")[0];
			createRMOSView(RMOSViews.MonitorMachine);
			dispose();
		});
		
		this.setVisible(true);		
	}

	private void createRCMList() {
		
		List<RCM> lstRCM = presenter.fetchRCMs();
		radioButtonItems = new JRadioButtonMenuItem[lstRCM.size()];
		bg= new ButtonGroup();
		int y=66;
		String name;
		for(int i=0;i<lstRCM.size();i++)
		{
			name=lstRCM.get(i).getMachineId()+ "-" + lstRCM.get(i).getLocation();
			radioButtonItems[i]=new JRadioButtonMenuItem(name);
			radioButtonItems[i].setBounds(40,y,103,21);
			radioButtonItems[i].setActionCommand(name);
			bg.add(radioButtonItems[i]);
			contentPane.add(radioButtonItems[i]);
			y+=23;
		}
		
	}

	public void clearSession()
	{
		RMOSGuiFactory.sessionOriginator = new SessionOriginator();
		RMOSGuiFactory.sessionCaretakerObj = new SessionCaretaker();
		sessionOriginator.setCredential(new Credentials("",""));
		RMOSGuiFactory.sessionCaretakerObj.add(RMOSGuiFactory.sessionOriginator.saveStateToMemento());
	}
	
	private void createMenu() {
		menu=new JMenu("Menu");
		mb=new JMenuBar(); 
		btn=new AbstractButton[5];
		
		btn[0]=new JMenuItem("Home");
		btn[0].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.Home);
			}
		});
		menu.add(btn[0]);
		
		btn[1]=new JMenuItem("Add machine");
		btn[1].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.AddMachine);
			}
		});
		menu.add(btn[1]);
		
		btn[2]=new JMenuItem("View Statistics (table)");
		btn[2].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.ViewStatsTable);
			}

		});
		menu.add(btn[2]);
		
		btn[3]=new JMenuItem("View Statistics (graph)");
		btn[3].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.ViewStatsGraph);
			}
		});
		menu.add(btn[3]);
		
		btn[4]=new JMenuItem("Logout");
		btn[4].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clearSession();
				createRMOSView(RMOSViews.Login);
			}

		});
		menu.add(btn[4]);
		mb.add(menu);  
		this.setJMenuBar(mb);		
	}
}
