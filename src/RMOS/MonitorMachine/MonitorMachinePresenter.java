package RMOS.MonitorMachine;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JCheckBox;

import RCM.IRCMMaterials;
import RCM.RCM;
import RCM.RCMView;
import RCM.RecyclableMaterialsDatabase;


public class MonitorMachinePresenter {

	private MonitorMachineView view;

	public MonitorMachinePresenter(MonitorMachineView view) {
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
			String url1 = "jdbc:mysql://localhost:3306/project";
			String user = "root";
			String password = "abcd";
			String sql="";
			String material_rate="";
			conn1=DriverManager.getConnection(url1, user, password);
			Statement st;
			if (conn1!=null) 
			{
				material_rate=convertListToString(machine.getAcceptedMaterials());
				sql = "update rcm set Material_Rate='"+ material_rate +"', Capacity= '"+machine.getBin().getCapacityInWeight()+"', UsedCapacity='"+machine.getBin().getUsedCapacityInWeight()+"',LastEmptyTime='"+machine.getBin().getLastEmptyDateTime()+"', Balance='"+machine.getMoneyBalance()+"' where Machine_Id= '"+ machine.getMachineId()+"'";                                                
				st=conn1.createStatement();
				st.executeUpdate(sql);
				st.close();

			}
		} catch (Exception ex) {
			System.out.println("An error occurred");
			ex.printStackTrace();
		}	
	}

	public RCM fetchMachineDetails() {
		Connection conn1=null;
		String url1 = "jdbc:mysql://localhost:3306/project";
		String user = "root";
		String password = "abcd";
		String sql="";
		String materials="";

		HashMap<String,Double> lstAcceptedMaterials = new HashMap<String,Double>();
		String qry="SELECT Machine_Id,Location,Material_Rate,Capacity,UsedCapacity,LastEmptyTime,Balance FROM rcm WHERE Machine_Id="+this.view.machineId;
		Statement st;
		RCM rcm=null;
		
		try {

			conn1=DriverManager.getConnection(url1, user, password);

			if (conn1!=null) 
			{
				System.out.println("Connected to the database");
			}

			st = conn1.createStatement();
			ResultSet rs=st.executeQuery(qry);

			while(rs.next())
			{
				rcm=new RCM();
				rcm.setMachineId(rs.getInt("Machine_Id"));
				rcm.setLocation(rs.getString("Location"));
				materials=rs.getString("Material_Rate");
				rcm.getBin().setCapacityInWeight(Double.parseDouble(rs.getString("Capacity")));
				rcm.getBin().setUsedCapacityInWeight(Double.parseDouble(rs.getString("UsedCapacity")));
				rcm.getBin().setLastEmptyDateTime(rs.getString("LastEmptyTime"));
				rcm.setMoneyBalance(Double.parseDouble(rs.getString("Balance")));
			}

			rs.close();
			st.close();
			rcm.setAcceptedMaterials(convertStringToList(materials));

		} catch (Exception ex) {
			System.out.println("An error occurred");
			ex.printStackTrace();
		}

		return rcm;

	}

	private HashMap<String, Double> convertStringToList(String materials) {
		HashMap<String,Double> map = null;
		String[] buffer;
		if(!materials.equals(""))
		{
			map=new HashMap<String,Double>();
			buffer=materials.split(",");

			for(int i=0;i<buffer.length;i++)
			{
				map.put(buffer[i].split(":")[0], Double.parseDouble(buffer[i].split(":")[1]));
			}
		}

		return map;
	}

	private String convertListToString(HashMap<String,Double> materials) {
		String str = "";
		if(materials!=null)
		{
			for(Map.Entry m : materials.entrySet()){    
				str+=m.getKey()+":"+m.getValue()+",";
			}  
			str=str.substring(0, str.length()-1);
		}

		return str;
	}
}
