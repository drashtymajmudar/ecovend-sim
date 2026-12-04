package RCM;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import RMOS.DatabaseConfig;

abstract class PaymentProcessTemplate
{  
	public RCMView view;
	public final boolean updateRCMWeight()
	{
		boolean isFull;
		double currentWeight=view.rcmMachine.getBin().getUsedCapacityInWeight();
		view.rcmMachine.getBin().setUsedCapacityInWeight(currentWeight+view.rcmMachine.getCurrentBill().getTotalWeight());  //needs validation
		if(view.rcmMachine.getBin().getUsedCapacityInWeight()==view.rcmMachine.getBin().getCapacityInWeight())
		{
			return true;
		}
		else
		{
			return false;
		}
	}

	public final void saveToDatabase()
	{
		Connection conn1=null;
		try {
			
			String sql="";
			conn1=DriverManager.getConnection(DatabaseConfig.URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD);
			Statement st;
			if (conn1!=null) 
			{
				sql="INSERT INTO billlog (Machine_Id, Weight, Date, TotalAmount) VALUES ("+view.rcmMachine.getMachineId()+","+view.rcmMachine.getCurrentBill().getTotalWeight()+",'"+view.rcmMachine.getCurrentBill().getDate()+"',"+view.rcmMachine.getCurrentBill().getTotalAmount()+")";
				st=conn1.createStatement();
				st.executeUpdate(sql);
				st.close();	
			}

		} catch (Exception ex) {
			System.out.println("An error occurred");
			ex.printStackTrace();
		}
	}

	public abstract void dispenseMoney();

	public final boolean updateRCMAmount() {

		boolean isOutOfBalance;
		boolean isCashSelected = view.chkCash.isSelected();
		if(isCashSelected && view.rcmMachine.getCurrentBill().getTotalAmount() <=view.rcmMachine.getMoneyBalance())
		{	
			double moneyBalance = view.rcmMachine.getMoneyBalance();
			view.rcmMachine.setMoneyBalance(moneyBalance-view.rcmMachine.getCurrentBill().getTotalAmount()); //needs validation
			if(view.rcmMachine.getMoneyBalance()==0)
			{
				return true;
			}	
			else
			{
				return false;
			}
		}
		return true;
	}	

	public final void processPayment()
	{
		updateRCMAmount();
		updateRCMWeight();
		saveToDatabase();
		dispenseMoney();
	}
}

