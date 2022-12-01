package RMOS.AddMachine;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import RCM.RCMView;
import RCM.EmptyBin.MachineBin;
import RMOS.Credentials;
import RMOS.RMOSGuiFactory;
import RMOS.RMOSViews;
import RMOS.SessionCaretaker;
import RMOS.SessionOriginator;

import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.AbstractButton;
import javax.swing.JButton;

public class AddMachineView extends RMOSGuiFactory {

	JPanel pnlAddMachine;
	JTextField txtLocation;
	AddMachinePresenter presenter;
	JCheckBox[] chkMaterials;
	JTextField[] rates;
	JPanel contentPane;
	int checkBoxY;
	JTextField txtBalance;
	JTextField txtCapacity;
	JMenu menu;
	AbstractButton[] btn;
	JMenuBar mb;
	
	public AddMachineView() {
		createView();
	}
	
	private void createView() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 400);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		createMenu();
		
        this.setSize(400,400);  
        this.setLayout(null);  
        this.setVisible(true); 
        
		this.presenter=new AddMachinePresenter(this);
		
		JLabel lblRMOS = new JLabel("RMOS");
		lblRMOS.setBounds(214, 10, 45, 13);
		getContentPane().add(lblRMOS);
		
		JLabel lblAddMachine = new JLabel("ADD MACHINE");
		lblAddMachine.setBounds(198, 33, 100, 13);
		getContentPane().add(lblAddMachine);
		
		JLabel lblLocation = new JLabel("Enter location:");
		lblLocation.setBounds(26, 55, 100, 13);
		getContentPane().add(lblLocation);
		
		txtLocation = new JTextField();
		txtLocation.setBounds(150, 52, 96, 19);
		getContentPane().add(txtLocation);
		txtLocation.setColumns(10);
		
		JLabel lblMaterials = new JLabel("Select Materials");
		lblMaterials.setBounds(26, 93, 100, 13);
		contentPane.add(lblMaterials);
		
		JLabel lblEnterBalance = new JLabel("Enter balance");
		lblEnterBalance.setBounds(26, 210, 100, 13);
		contentPane.add(lblEnterBalance);
		
		txtBalance = new JTextField();
		txtBalance.setBounds(150, 210, 96, 19);
		contentPane.add(txtBalance);
		txtBalance.setColumns(10);
		
		JLabel lblCapacity = new JLabel("Enter capacity:");
		lblCapacity.setBounds(26, 235, 100, 13);
		contentPane.add(lblCapacity);
		
		txtCapacity = new JTextField();
		txtCapacity.setColumns(10);
		txtCapacity.setBounds(150, 235, 96, 19);
		contentPane.add(txtCapacity);
	
		JButton btnDone = new JButton("Done");
		btnDone.setBounds(161, 291, 85, 21);
		btnDone.addActionListener((ActionEvent e) -> 
		{
			RCM rcm;
			MachineBin bin;
			HashMap<String,Double> selectedMaterials=getSelectedItems();
			try 
			{
				rcm= new RCM();
				bin=new MachineBin();
				rcm.setMachineId(new Random().nextInt(1000,3000));
				rcm.setLocation(txtLocation.getText());
				
				if(selectedMaterials.size()>0)
				{
					rcm.setAcceptedMaterials(selectedMaterials);
					rcm.setMoneyBalance(Double.parseDouble(txtBalance.getText()));
					bin.setCapacityInWeight(Double.parseDouble(txtCapacity.getText()));
					bin.setUsedCapacityInWeight(0);
					DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");  
					LocalDateTime now = LocalDateTime.now();  
					bin.setLastEmptyDateTime(dtf.format(now));
					rcm.setBin(bin);
					presenter.saveToDatabase(rcm);
					RCMView v = new RCMView(rcm);
					v.setVisible(true);
				}
				else
				{
					throw new Exception();
				}
			}
			catch(Exception e1)
			{
				JOptionPane.showMessageDialog(this, "Please enter data all the data in correct format");
				rcm=null;
			}
			
		});
		contentPane.add(btnDone);
		
		showMaterialsCheckboxes();
		
		this.setVisible(true);
		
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
		
		btn[1]=new JMenuItem("Select machine");
		btn[1].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.SelectMachine);
			}

		});
		menu.add(btn[1]);
		
		btn[2]=new JMenuItem("View Statistics (graph)");
		btn[2].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.ViewStatsGraph);
			}

		});
		menu.add(btn[2]);
		
		btn[3]=new JMenuItem("View Statistics (table)");
		btn[3].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.ViewStatsTable);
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
	
	private HashMap<String,Double> getSelectedItems()
	{
		HashMap<String,Double> selectedMaterials = new HashMap<String,Double>();
		try 
		{
			for(int i=0;i<chkMaterials.length;i++)
			{
				if(chkMaterials[i].isSelected())
				{
					selectedMaterials.put(chkMaterials[i].getText(),Double.parseDouble(rates[i].getText()));
				}
			}
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(this, "Please select at least one material.");
			
		}
		return selectedMaterials;
	}
	
	private void showMaterialsCheckboxes() {
		
		HashMap<String,Double> materials=presenter.getMaterialsMenu();
		int y=89;
		int i=0;
		List<Integer> lstUpdate = new ArrayList<Integer>(); 
		chkMaterials=new JCheckBox[materials.size()];
		rates=new JTextField[materials.size()];
		 for(Map.Entry m : materials.entrySet()){    
			 JCheckBox chk = new JCheckBox(m.getKey().toString());
				chk.setForeground(Color.BLACK);
				chk.setBounds(150,y,93,21);
				chk.setToolTipText(m.getKey().toString());
				contentPane.add(chk);
				chkMaterials[i]=chk;
			
			JTextField txt = new JTextField();
			txt.setBounds(249,y,96,19);
			checkBoxY=y;
			contentPane.add(txt);
			rates[i]=txt;
			y+=23; 
			i++;
		 }  
	}
	
	public void clearSession()
	{
		RMOSGuiFactory.sessionOriginator = new SessionOriginator();
		RMOSGuiFactory.sessionCaretakerObj = new SessionCaretaker();
		sessionOriginator.setCredential(new Credentials("",""));
		RMOSGuiFactory.sessionCaretakerObj.add(RMOSGuiFactory.sessionOriginator.saveStateToMemento());
	}

}
