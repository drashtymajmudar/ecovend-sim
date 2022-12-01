package RCM;

import java.awt.event.ActionEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.border.EmptyBorder;

import RCM.Billing.StandardBillBuilder;
import RCM.EmptyBin.MachineBin;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JCheckBox;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.Color;


public class RCMView extends JFrame {
	
	JPanel contentPane;
	RCMPresenter presenter;
	RCM rcmMachine;
	JTextField textField;
	JCheckBox[] chkSelectedMaterials;
	JTextField[] insertedWeights;
	ButtonGroup chkMoney;
	JTextArea txtResult;
	JLabel lblRCM;
	JLabel lblMoneyType;
	JLabel lblSelectMaterial_1; 
	JRadioButtonMenuItem chkCash;
	JRadioButtonMenuItem chkCoupon;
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
	EmptyBinCommand emptyCommand;
	PaymentProcessTemplate templateObj;
	
	public RCMView(RCM rcmMat) {
				
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 550);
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
		
		chkMoney=new ButtonGroup();
		chkCash = new JRadioButtonMenuItem("Cash"); 
		chkCash.setBounds(162, 147, 55, 21);	
		chkCash.setActionCommand("Cash");
		chkCoupon = new JRadioButtonMenuItem("Coupon");
		chkCoupon.setBounds(229, 147, 93, 21);
		chkCash.setActionCommand("Coupon");
		chkMoney.add(chkCash);
		chkMoney.add(chkCoupon);
		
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
			StandardBillBuilder bldr=new StandardBillBuilder();
			rcmMachine.setCurrentBill(bldr.getBill(this.rcmMachine, transObj));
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
			templateObj=new CashPayment();
			templateObj.view=this;
			templateObj.processPayment();
			updateMachineState(RCMState.PRE_SECLECTION);
		});
		btnClaimCash.setEnabled(false);
		
		btnClaimCoupon = new JButton("Claim Coupon");
		btnClaimCoupon.setBounds(190, 470, 120, 21);
		btnClaimCoupon.addActionListener((ActionEvent e) -> 
		{
			templateObj=new CouponPayment();
			templateObj.view=this;
			templateObj.processPayment();
			updateMachineState(RCMState.PRE_SECLECTION);
		});
		btnClaimCoupon.setEnabled(false);
		
		btnEmptyMachine = new JButton("Empty Machine");
		btnEmptyMachine.setBounds(340, 470, 130, 21);
		btnEmptyMachine.addActionListener((ActionEvent e) ->
		{
			buttonClicked();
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
		emptyCommand=new EmptyBinCommand();
		rcmMachine=rcmMat;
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
		
		JLabel lblId_1 = new JLabel(Integer.toString(rcmMachine.getMachineId()));
		lblId_1.setBounds(95, 23, 45, 13);
		contentPane.add(lblId_1);
		
		JLabel lblLocationValue = new JLabel(rcmMachine.getLocation());
		lblLocationValue.setBounds(95, 46, 122, 13);
		contentPane.add(lblLocationValue);
		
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
			
			if(emptyCount==chkSelectedMaterials.length || chkMoney.getSelection()==null)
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
			if(rcmMachine.getMoneyBalance()>0 && rcmMachine.getBin().getUsedCapacityInWeight()<rcmMachine.getBin().getCapacityInWeight())
			{
				enableSelection(true,true);
				enableInsertion(false,true);
				allowPayment(false);
				btnEmptyMachine.setEnabled(emptyCommand.enable(false));
				lblMoneyStatus.setText("");
				lblCapacityStatus.setText("");
			}
			else if(rcmMachine.getMoneyBalance()==0 && rcmMachine.getBin().getUsedCapacityInWeight()<rcmMachine.getBin().getCapacityInWeight())
			{
				enableSelection(true,true);
				enableInsertion(false,true);
				allowPayment(false);
				btnEmptyMachine.setEnabled(emptyCommand.enable(false));
				lblMoneyStatus.setText("No cash. Only coupons available.");
				lblCapacityStatus.setText("");
			}
			else if(rcmMachine.getBin().getUsedCapacityInWeight() == rcmMachine.getBin().getCapacityInWeight() && rcmMachine.getMoneyBalance()==0)
			{
				enableSelection(false,true);
				enableInsertion(false,true);
				allowPayment(false);
				btnEmptyMachine.setEnabled(emptyCommand.enable(true));
				lblMoneyStatus.setText("No cash. Only coupons available.");
				lblCapacityStatus.setText("Machine is full.");
			}
			else if(rcmMachine.getBin().getUsedCapacityInWeight() == rcmMachine.getBin().getCapacityInWeight() && rcmMachine.getMoneyBalance()>0)
			{
				enableSelection(false,true);
				enableInsertion(false,true);
				allowPayment(false);
				btnEmptyMachine.setEnabled(emptyCommand.enable(true));
				lblMoneyStatus.setText("");
				lblCapacityStatus.setText("Machine is full.");
			}
		}
		else if(state==RCMState.POST_SELECTION)
		{
			enableSelection(false,false);
			enableInsertion(true,false);
			allowPayment(false);
			btnEmptyMachine.setEnabled(emptyCommand.enable(false));
		}
		else if(state==RCMState.POST_INSERTION)
		{
			enableSelection(false,false);
			enableInsertion(false,false);
			allowPayment(true);
			btnEmptyMachine.setEnabled(emptyCommand.enable(false));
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
			chkCash.setSelected(clearFields);
			chkCoupon.setEnabled(flag);	
			chkCoupon.setSelected(true);
		}
		else
		{
			chkCash.setEnabled(flag);
			chkCoupon.setEnabled(flag);	
		}
			
		if(clearFields)
		{
			chkCash.setSelected(!clearFields);
			chkCoupon.setSelected(!clearFields);	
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
			if(chkCash.isSelected() && rcmMachine.getMoneyBalance()>0 && !(rcmMachine.getMoneyBalance()-rcmMachine.getCurrentBill().getTotalAmount() <0))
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
		double weightDifference=rcmMachine.getBin().getCapacityInWeight()-rcmMachine.getBin().getUsedCapacityInWeight();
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

	private Transaction setTransactionObject() 
	{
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
			
			if(chkMoney.getSelection()!=null && transObj!=null)
			{
				money=new Money();
				money.setTypeName(chkMoney.getSelection().getActionCommand());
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
	
	public void buttonClicked()
	{
		emptyCommand.execute(rcmMachine.getBin());
		updateMachineState(RCMState.PRE_SECLECTION);
	}
	
	class EmptyBinCommand implements Command
	{
		EmptyBinCommand(){}
		public MachineBin execute(MachineBin bin) {
			bin.setUsedCapacityInWeight(0);
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");  
			LocalDateTime now = LocalDateTime.now();  
			bin.setLastEmptyDateTime(dtf.format(now));
			return bin;
		}
		
		public boolean enable(boolean state)
		{
			return state;
		}
	}
}
