package RCM;

import java.awt.EventQueue;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.DataFormatException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import RMOS.RMOSViews;
import RMOS.Login.LoginModel;
import ecoRe.RCM;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JCheckBox;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.Color;

public class RCMView extends JFrame {
//test case not working: 500lb done and no message. machine is notstopped
	
	JPanel contentPane;
	RCMPresenter presenter;
	RCM rcmMachine;
	JTextField textField;
	JCheckBox[] chkSelectedMaterials;
	JTextField[] insertedWeights;
	CheckboxGroup chkMoney;
	JTextArea txtResult;
	JLabel lblRCM;
	JLabel lblMoneyType;
	JLabel lblSelectMaterial_1; 
	Checkbox chkCash;
	Checkbox chkCoupon;
	JLabel lblInsert;
	JButton btnDone; 
	JButton btnClaimCash; 
	JButton btnClaimCoupon;
	JButton btnEmptyMachine;
	JLabel lblMachineStatus;
	JLabel lblId;
	JLabel lblLocation;
	JButton btnFinishedSelection;
	JLabel lblCapacityStatus;
	JLabel lblMoneyStatus;
		
	public RCMView() {
				
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 550, 550);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblRCM = new JLabel("RCM");
		lblRCM.setBounds(252, 10, 45, 13);
	
		lblMoneyType = new JLabel("Select Money Type:");
		lblMoneyType.setBounds(10, 147, 117, 13);
	
		lblSelectMaterial_1 = new JLabel("Select Material:");
		lblSelectMaterial_1.setBounds(10, 102, 100, 13);
		
		chkMoney = new CheckboxGroup(); 
		chkCash = new Checkbox("Cash",chkMoney,true);
		chkCash.setBounds(162, 147, 55, 21);		
		
		chkCoupon = new Checkbox("Coupon",chkMoney,true);
		chkCoupon.setBounds(229, 147, 93, 21);
		
		btnFinishedSelection = new JButton("Finished Selection");
		btnFinishedSelection.setBounds(204, 174, 150, 21);
		btnFinishedSelection.addActionListener((ActionEvent e) -> 
		{
			if(validateSelection())
			{
				updateMachineState(RCMState.POST_SELECTION);			
			}		
		});
		
		lblInsert = new JLabel("----INSERT MATERIALS----");
		lblInsert.setBounds(204, 206, 150, 13);
		
		btnDone = new JButton("Finished Inserting");
		btnDone.setBounds(204, 269, 150, 21);
		btnDone.addActionListener((ActionEvent e) -> {
		
		if(performValidation())
		{
			Transaction transObj=setTransactionObject();
			rcmMachine.setCurrentBill(presenter.createBill(transObj));  
			updateMachineState(RCMState.POST_INSERTION);
			updateResult();
		}});
		
		txtResult = new JTextArea();
		txtResult.setEditable(false);
		txtResult.setBounds(10, 324, 496, 121);
		
		btnClaimCash = new JButton("Claim Cash");
		btnClaimCash.setBounds(40, 470, 100, 21);
		btnClaimCash.addActionListener((ActionEvent e) -> 
		{
			JOptionPane.showMessageDialog(this,
				    "This is cash of $"+this.rcmMachine.getCurrentBill().getTotalAmount(),
				    "Claim your money.",
				    JOptionPane.PLAIN_MESSAGE);
			presenter.updateRCMAmount(chkCash.getState());
			presenter.updateRCMCapacity();
			updateMachineState(RCMState.PRE_SECLECTION);
		});
		btnClaimCash.setEnabled(false);
		
		btnClaimCoupon = new JButton("Claim Coupon");
		btnClaimCoupon.setBounds(190, 470, 120, 21);
		btnClaimCoupon.addActionListener((ActionEvent e) -> 
		{
			JOptionPane.showMessageDialog(this,
				    "This is coupon of $"+this.rcmMachine.getCurrentBill().getTotalAmount(),
				    "Claim your money.",
				    JOptionPane.PLAIN_MESSAGE);
			presenter.updateRCMAmount(chkCash.getState());
			presenter.updateRCMCapacity();
			updateMachineState(RCMState.PRE_SECLECTION);
		});
		btnClaimCoupon.setEnabled(false);
		
		btnEmptyMachine = new JButton("Empty Machine");
		btnEmptyMachine.setBounds(340, 470, 130, 21);
		btnEmptyMachine.addActionListener((ActionEvent e) ->
		{
			rcmMachine.setUsedCapacityInWeight(0);
			updateMachineState(RCMState.PRE_SECLECTION);
		});
				
		lblMachineStatus = new JLabel("Machine Status:");
		lblMachineStatus.setBounds(10, 72, 100, 13);
				
		lblId = new JLabel("ID:");
		lblId.setBounds(10, 23, 45, 13);
				
		lblLocation = new JLabel("Location:");
		lblLocation.setBounds(10, 46, 55, 13);
		
		lblCapacityStatus = new JLabel("");
		lblCapacityStatus.setBounds(105, 72, 90, 13);
		
		lblMoneyStatus = new JLabel("");
		lblMoneyStatus.setBounds(210, 72, 90, 13);
		
		this.presenter=new RCMPresenter(this);
		initializeRCM();
		contentPane.add(lblRCM);
		contentPane.add(lblId);
		contentPane.add(lblLocation);
		contentPane.add(lblMachineStatus);
		contentPane.add(lblSelectMaterial_1);
		showMaterialsCheckboxes();
		contentPane.add(lblMoneyType);
		contentPane.add(chkCash);
		contentPane.add(chkCoupon);
		contentPane.add(btnFinishedSelection);
		contentPane.add(lblInsert);
		showWeightTextBoxes();
		contentPane.add(btnDone);
		contentPane.add(txtResult);
		contentPane.add(btnClaimCash);
		contentPane.add(btnClaimCoupon);
		contentPane.add(btnEmptyMachine);
		contentPane.add(lblCapacityStatus);	
		contentPane.add(lblMoneyStatus);
		
		updateMachineState(RCMState.PRE_SECLECTION);
		
	}


	private boolean validateSelection() {
		double weight;
		int emptyCount=0;
		try 
		{
			for(int i=0;i<chkSelectedMaterials.length;i++)
			{
				if(!chkSelectedMaterials[i].isSelected())
				{
					emptyCount++;
				}
			}
			
			if(emptyCount==chkSelectedMaterials.length || chkMoney.getSelectedCheckbox()==null)
			{
				throw new Exception();
			}
			
			return true;
			
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(this, "****Please select material and money type.****");
			return false;
		}
				
	}
	
	private void updateMachineState(RCMState state) {
		if(state==RCMState.PRE_SECLECTION)
		{
			if(rcmMachine.getMoneyBalance()>0 && rcmMachine.getUsedCapacityInWeight()<rcmMachine.getCapacityInWeight())
			{
				enableSelection(true,true);
				enableInsertion(false,true);
				allowPayment(false);
				btnEmptyMachine.setEnabled(false);
				lblMoneyStatus.setText("");
			}
			else if(rcmMachine.getMoneyBalance()==0 && rcmMachine.getUsedCapacityInWeight()<rcmMachine.getCapacityInWeight())
			{
				enableSelection(true,true);
				enableInsertion(false,true);
				allowPayment(false);
				btnEmptyMachine.setEnabled(false);
				lblMoneyStatus.setText("No cash. Only coupons available.");
			}
			else if(rcmMachine.getUsedCapacityInWeight() == rcmMachine.getCapacityInWeight() && rcmMachine.getMoneyBalance()==0)
			{
				enableSelection(false,true);
				enableInsertion(false,true);
				allowPayment(false);
				btnEmptyMachine.setEnabled(true);
				lblMoneyStatus.setText("No cash. Only coupons available.");
				lblCapacityStatus.setText("Machine is full.");
			}
			else if(rcmMachine.getUsedCapacityInWeight() == rcmMachine.getCapacityInWeight() && rcmMachine.getMoneyBalance()>0)
			{
				enableSelection(false,true);
				enableInsertion(false,true);
				allowPayment(false);
				btnEmptyMachine.setEnabled(true);
				lblMoneyStatus.setText("");
				lblCapacityStatus.setText("Machine is full.");
				
			}
		}
		else if(state==RCMState.POST_SELECTION)
		{
			enableSelection(false,false);
			enableInsertion(true,false);
			allowPayment(false);
			btnEmptyMachine.setEnabled(false);	
		}
		else if(state==RCMState.POST_INSERTION)
		{
			enableSelection(false,false);
			enableInsertion(false,false);
			allowPayment(true);
			btnEmptyMachine.setEnabled(false);
		}
				
	}

	private void enableSelection(boolean flag,boolean clearFields)
	{
		for(int i=0;i<chkSelectedMaterials.length;i++)
		{
			chkSelectedMaterials[i].setEnabled(flag);
			
			if(clearFields)
			{
				chkSelectedMaterials[i].setSelected(!clearFields);
			}
		}
		
		if(rcmMachine.getMoneyBalance()==0)
		{
			chkCash.setEnabled(false);
			chkCash.setState(false);
			chkCoupon.setEnabled(flag);	
			chkCoupon.setState(true);
		}
		else
		{
			chkCash.setEnabled(flag);
			chkCoupon.setEnabled(flag);	
		}
			
		if(clearFields)
		{
			chkCash.setState(!clearFields);
			chkCoupon.setState(!clearFields);	
		}
		btnFinishedSelection.setEnabled(flag);
	}
	
	private void enableInsertion(boolean flag,boolean clearFields) {
		
		for(int i=0;i<insertedWeights.length;i++)
		{
			if(clearFields)
			{
				insertedWeights[i].setText("");
			}
			if(chkSelectedMaterials[i].isSelected() && flag)
			{
				insertedWeights[i].setEnabled(true);
			}
			else
			{
				insertedWeights[i].setEnabled(false);
			}
		}
			
		btnDone.setEnabled(flag);
		    
		if(clearFields)
		{
			txtResult.setText("");
		}
	    
	}
	
	private void allowPayment(boolean flag)
	{
		if(flag)
		{
			if(chkCash.getState() && rcmMachine.getMoneyBalance()>0 && !(rcmMachine.getMoneyBalance()-rcmMachine.getCurrentBill().getTotalAmount()<0))
			{
				btnClaimCash.setEnabled(true);
				btnClaimCoupon.setEnabled(false);
			}
			else
			{
				btnClaimCash.setEnabled(false);
				btnClaimCoupon.setEnabled(true);
			}
		}
		else
		{
			btnClaimCash.setEnabled(false);
			btnClaimCoupon.setEnabled(false);
			
		}
		
	}
	
	private boolean performValidation() {
		 
		//no input condition
		//invalid entry in textfield, no input in textfield despite checkbox checked
		//full capacity				
		int emptyCount=0;
		double weightSum=0,costSum=0;
		double weightDifference=rcmMachine.getCapacityInWeight()-rcmMachine.getUsedCapacityInWeight();
		try 
		{
			for(int i=0;i<chkSelectedMaterials.length;i++)
			{
				if(!chkSelectedMaterials[i].isSelected())
				{
					emptyCount++;
				}
			}
			
			if(emptyCount==chkSelectedMaterials.length)
			{
				throw new Exception("Please select a material.");
			}
			
			
			for(int i=0;i<chkSelectedMaterials.length;i++)
			{
				if(insertedWeights[i].getText()==null && !chkSelectedMaterials[i].isSelected())
				{
					throw new Exception("Please enter weight of the selected materials in correct format");
				}
				if(insertedWeights[i].getText()!=null && chkSelectedMaterials[i].isSelected())
				{
					weightSum+=Double.parseDouble(insertedWeights[i].getText()); 
				}
			}
			
			
			if(weightSum>weightDifference)
			{
				throw new Exception("Machine is full. Please enter total weight less than or equal to "+ weightDifference);
			}
			
			return true;
			
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(this, e.getMessage());
			return false;
		}
		
	}

	private void updateResult() {
		String result= "Materials Insterted: \n";
		
		for(String s : rcmMachine.getCurrentBill().getMaterialsInserted())
		{
			result+=s+"\n";
		}
		result+="Total Weight:"+ rcmMachine.getCurrentBill().getTotalWeight()+"lb \n";
		result+="Total Amount: $"+ rcmMachine.getCurrentBill().getTotalAmount();
		
		txtResult.setText(result);
	}

	private Transaction setTransactionObject() {

		Transaction transObj=new Transaction();
		ArrayList<MaterialWeight> materialWeights=new ArrayList<MaterialWeight>(); 
		MaterialWeight mw;
		Money money;
		
		try 
		{
			for(int i=0;i<chkSelectedMaterials.length;i++)
			{
				if(chkSelectedMaterials[i].isSelected())
				{
					mw = new MaterialWeight();
					mw.setInsertedMaterial(chkSelectedMaterials[i].getToolTipText());
					mw.setWeight(Double.parseDouble(insertedWeights[i].getText()));
					materialWeights.add(mw);
				}
			}
			
			if(materialWeights.size()>0)
			{
				transObj.setInsertedMaterialWeights(materialWeights);
			}
			else
			{
				transObj=null;
			}
			
			if(chkMoney.getSelectedCheckbox()!=null && transObj!=null)
			{
				money=new Money();
				money.setTypeName(chkMoney.getSelectedCheckbox().getLabel());
				transObj.setSelectedMoneyType(money);
			}
			else
			{
				transObj=null;
			}
			
		}
		
		catch(Exception e)
		{
			transObj=null;
		}
		
		return transObj;
	}

	private void initializeRCM() {
		this.rcmMachine=presenter.initializeRCM();
	}

	private void showMaterialsCheckboxes() {
		
		HashMap<String,Double> materials = null;
		materials=rcmMachine.getAcceptedMaterials();
		int x=10;
		int i=0;
		List<Integer> lstUpdate = new ArrayList<Integer>(); 
		chkSelectedMaterials=new JCheckBox[materials.size()];
		 for(Map.Entry m : materials.entrySet()){    
			 JCheckBox chk = new JCheckBox(m.getKey().toString()+"($"+m.getValue().toString()+")");
				chk.setForeground(Color.BLACK);
				chk.setBounds(x,121,100,21);
				chk.setToolTipText(m.getKey().toString());
				contentPane.add(chk);
				chkSelectedMaterials[i]=chk;
				x+=101; 
				i++;
		 }  
		
				
	}
	
	private void showWeightTextBoxes()
	{
		HashMap<String,Double> materials = null;
		materials=rcmMachine.getAcceptedMaterials();
		insertedWeights = new JTextField[materials.size()];
		JLabel lblMaterial;
		JTextField txtWeight;
		int x=10;
		int i=0;
		for(Map.Entry m : materials.entrySet()){    
			lblMaterial=new JLabel(m.getKey().toString()+":");
			lblMaterial.setBounds(x,230,50,13);
			txtWeight=new JTextField();
			txtWeight.setBounds(x+51, 230,50 ,19);
			txtWeight.setEnabled(false);
			contentPane.add(lblMaterial);
			contentPane.add(txtWeight);
			insertedWeights[i]=txtWeight;
			x+=131;
			i++;
		 }  
			
	}
}
