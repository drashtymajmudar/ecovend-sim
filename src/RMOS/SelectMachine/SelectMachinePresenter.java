package RMOS.SelectMachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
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


public class SelectMachinePresenter {

	private SelectMachineView view;

	public SelectMachinePresenter(SelectMachineView view) {
		super();
		this.view = view;
	}

	public List<RCM> fetchRCMs()
	{
		Connection conn1=null;
		String url1 = "jdbc:mysql://localhost:3306/project";
		String user = "root";
		String password = "abcd";
		String sql="";
		List<RCM> lstRCM = new ArrayList<RCM>();
		String qry="SELECT distinct Machine_Id,Location FROM rcm";
		Statement st;
		RCM rcm;
		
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
				lstRCM.add(rcm);
			}
			rs.close();
			st.close();
			

		} catch (Exception ex) {
			System.out.println("An error occurred");
			ex.printStackTrace();
		}
		
		return lstRCM;
		
	}
}
