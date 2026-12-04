package RMOS.AddMachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import RCM.IRCMMaterials;
import RCM.RCM;
import RCM.RCMView;
import RCM.RecyclableMaterialsDatabase;
import RMOS.DatabaseConfig;


public class AddMachinePresenter {

	private AddMachineView view;

	public AddMachinePresenter(AddMachineView view) {
		super();
		this.view = view;
	}

	public HashMap<String,Double> getMaterialsMenu()
	{
		IRCMMaterials utility=new RecyclableMaterialsDatabase(); 
		HashMap<String,Double> lstMaterials= utility.getMaterialsMenu();
		if(lstMaterials.size()>0)
		{
			return lstMaterials;
		}
		return null;
	}

	public void saveToDatabase(RCM machine)
	{
		Connection conn1=null;
		try {
			
			String sql="";
			String materials="";
			conn1=DriverManager.getConnection(DatabaseConfig.URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD);
			Statement st;
			if (conn1!=null) 
			{
				for(Map.Entry m : machine.getAcceptedMaterials().entrySet()){
					materials+=m.getKey()+":"+m.getValue()+",";
				}
				materials=materials.substring(0, materials.length()-1);
				sql = "insert into rcm values("+"'"+machine.getMachineId()+"','"+machine.getLocation()+"','"+materials+"','"+machine.getBin().getCapacityInWeight()+"','"+machine.getBin().getUsedCapacityInWeight()+"','"+machine.getBin().getLastEmptyDateTime()+"','"+machine.getMoneyBalance()+"')";
				st=conn1.createStatement();
				st.executeUpdate(sql);
				st.close();
			}			
			
		} catch (Exception ex) {
			System.out.println("An error occurred");
			ex.printStackTrace();
		}	
	}

}
