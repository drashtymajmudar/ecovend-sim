package RMOS;

import javax.swing.JFrame;
import javax.swing.JPanel;

import RMOS.AddMachine.AddMachineView;
import RMOS.Home.HomeView;
import RMOS.Login.LoginView;
import RMOS.MonitorMachine.MonitorMachineView;
import RMOS.SelectMachine.SelectMachineView;
import RMOS.ViewStatistics.ViewStatisticsView;
import RMOS.ViewStatisticsTable.ViewStatisticsViewTable;


public class RMOSGuiFactory extends JFrame {
	
	public static String id;
	public static SessionCaretaker sessionCaretakerObj;
	public static SessionOriginator sessionOriginator;
	public static String title;
	
	public RMOSGuiFactory() {
	}
	
	static private RMOSGuiFactory instance_=new RMOSGuiFactory();
	
	public static void createRMOSView(RMOSViews vw)
	{
		instance_.setTitle("EcoRe");
		if(instance_!=null)
		{
			instance_.dispose();
		}
		if(vw==RMOSViews.Home)
		{
			instance_= new HomeView();
		}
		else if(vw == RMOSViews.AddMachine)
		{
			instance_= new AddMachineView();
		}
		else if(vw == RMOSViews.SelectMachine)
		{
			instance_= new SelectMachineView();
		}
		else if(vw == RMOSViews.Login)
		{
			instance_= new LoginView();
		}
		else if(vw == RMOSViews.ViewStatsTable)
		{
			instance_= new ViewStatisticsViewTable();			
		}
		else if(vw == RMOSViews.ViewStatsGraph)
		{
			instance_= new ViewStatisticsView();			
		}
		else if(vw == RMOSViews.MonitorMachine)
		{
			instance_= new MonitorMachineView(id);			
		}
		
	}
	
	static public RMOSGuiFactory instance() {
		return instance_;
	}

}
