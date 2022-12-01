package RMOS.MonitorMachine;

import java.awt.Color;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import RCM.RCM;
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

public class MonitorMachineView extends RMOSGuiFactory {

	private JPanel pnlMonitorMachine;
	private JTextField txtLocation;
	MonitorMachinePresenter presenter;
	JCheckBox[] chkMaterials;
	JTextField[] rates;
	JPanel contentPane;
	int checkBoxY;
	JTextField txtBalance;
	JTextField txtCapacity;
	String machineId;
	HashMap<String,Double> selectedMaterials;
	RCM rcm;
	JMenu menu;
	AbstractButton logoutBtn,backBtn;
	JMenuBar mb;
	
	
	public MonitorMachineView(String machineId) {
		this.machineId=machineId;
		createView();
	}
	
	private void createView() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 400);
		
		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		createMenu();
		
		this.presenter=new MonitorMachinePresenter(this);
		
		JLabel lblRMOS = new JLabel("RMOS");
		lblRMOS.setBounds(214, 10, 45, 13);
		contentPane.add(lblRMOS);
		
		JLabel lblMonitorMachine = new JLabel("MONITOR MACHINE");
		lblMonitorMachine.setBounds(198, 33, 100, 13);
		contentPane.add(lblMonitorMachine);
		
		rcm=presenter.fetchMachineDetails();
		
		JLabel lblLocation = new JLabel("Location:");
		lblLocation.setBounds(26, 55, 100, 13);
		contentPane.add(lblLocation);
		
		txtLocation = new JTextField();
		txtLocation.setBounds(150, 52, 96, 19);
		contentPane.add(txtLocation);
		txtLocation.setColumns(10);
		txtLocation.setText(rcm.getLocation());
		txtLocation.setEnabled(false);
		
		showMaterialsCheckboxes();
		
		JLabel lblMaterials = new JLabel("Materials:");
		lblMaterials.setBounds(26, 93, 100, 13);
		contentPane.add(lblMaterials);
		setMaterialsSection();
		
		JLabel lblEnterBalance = new JLabel("Balance:");
		lblEnterBalance.setBounds(26, 210, 100, 13);
		contentPane.add(lblEnterBalance);
		
		txtBalance = new JTextField();
		txtBalance.setBounds(150, 210, 96, 19);
		contentPane.add(txtBalance);
		txtBalance.setColumns(10);
		txtBalance.setText(Double.toString(rcm.getMoneyBalance()));
		
		JLabel lblCapacity = new JLabel("Capacity:");
		lblCapacity.setBounds(26, 235, 100, 13);
		contentPane.add(lblCapacity);
		
		txtCapacity = new JTextField();
		txtCapacity.setColumns(10);
		txtCapacity.setBounds(150, 235, 96, 19);
		contentPane.add(txtCapacity);
		txtCapacity.setText(Double.toString(rcm.getBin().getCapacityInWeight()));
		
		JButton btnDone = new JButton("Done");
		btnDone.setBounds(161, 291, 85, 21);
		btnDone.addActionListener((ActionEvent e) -> 
		{
			
			HashMap<String,Double> selectedMaterials=getSelectedItems();
			
			try 
			{
				
				if(selectedMaterials.size()>0)
				{
					rcm.setAcceptedMaterials(selectedMaterials);
					rcm.setMoneyBalance(Double.parseDouble(txtBalance.getText()));
					rcm.getBin().setCapacityInWeight(Double.parseDouble(txtCapacity.getText()));
					rcm.getBin().setUsedCapacityInWeight(0);
					presenter.saveToDatabase(rcm);
					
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
		
		this.setVisible(true);
		
	}

	private void createMenu() {
		menu=new JMenu("Menu");
		mb=new JMenuBar(); 
		
		backBtn=new JMenuItem("Back");
		backBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.SelectMachine);
			}

		});		
		logoutBtn=new JMenuItem("Logout");
		logoutBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clearSession();
				createRMOSView(RMOSViews.Login);
			}

		});
		menu.add(logoutBtn);
		menu.add(backBtn);
		mb.add(menu);  
		this.setJMenuBar(mb);		
	}

	private void setMaterialsSection() {
		
		String materialName="";
		for(int i=0;i<chkMaterials.length;i++)
		{
			materialName=chkMaterials[i].getText();
			if(rcm.getAcceptedMaterials().containsKey(materialName))
			{
				chkMaterials[i].setSelected(true);
				rates[i].setText(rcm.getAcceptedMaterials().get(materialName).toString());
			}
		}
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
