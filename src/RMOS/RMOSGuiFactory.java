package RMOS;

import javax.swing.JFrame;
import javax.swing.JPanel;

import RMOS.Home.HomeView;
import RMOS.Login.LoginView;


public abstract class RMOSGuiFactory extends JFrame {
	
	public RMOSGuiFactory createRMOSView(RMOSViews vw)
	{
		if(vw==RMOSViews.Home)
		{
			return new HomeView();
		}
		else if(vw == RMOSViews.AddMachine)
		{
			//return new RMOSAddView();
		}
		else if(vw == RMOSViews.MonitorMachine)
		{
			//return new RMOSMonitorView();
		}
		else if(vw == RMOSViews.Login)
		{
			return new LoginView();
		}
		
		return null;
	}
	
	public void setRMOSScreen(RMOSViews vw)
	{
		
	}
	

}
