package RMOS.ViewStatisticsTable;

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
import RMOS.WeightDataPoint;


public class ViewStatisticsPresenter {

	private ViewStatisticsViewTable view;

	public ViewStatisticsPresenter(ViewStatisticsViewTable view) {
		super();
		this.view = view;
	}

	public List<WeightDataPoint> fetchWeightGraphDetails() {
		Connection conn1=null;
		String url1 = "jdbc:mysql://localhost:3306/project";
		String user = "root";
		String password = "abcd";
		String sql="";
		List<WeightDataPoint> data = new ArrayList<WeightDataPoint>();
		String qry="select machine_id, sum(weight) as total_weight, week(Date) as week from project.billlog group by machine_id,week(Date) order by week";
		Statement st;
		WeightDataPoint datapoint;
		
		try {
			
			conn1=DriverManager.getConnection(url1, user, password);
			
			if (conn1!=null) 
			{
				st = conn1.createStatement();
				ResultSet rs=st.executeQuery(qry);
				
				while(rs.next())
				{
					datapoint=new WeightDataPoint();
					datapoint.setValue(rs.getDouble("total_weight"));
					datapoint.setRowKey(Integer.toString(rs.getInt("Machine_Id")));
					datapoint.setColumnKey(Integer.toString(rs.getInt("week")));
					data.add(datapoint);
				}
				rs.close();
				st.close();
				
			}
			
			
		} catch (Exception ex) {
			System.out.println("An error occurred");
			ex.printStackTrace();
		}
		
		return data;
		
		
	}
}
