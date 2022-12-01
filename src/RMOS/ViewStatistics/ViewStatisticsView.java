package RMOS.ViewStatistics;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;

import RMOS.Credentials;
import RMOS.RMOSGuiFactory;
import RMOS.RMOSViews;
import RMOS.SessionCaretaker;
import RMOS.SessionOriginator;
import RMOS.WeightDataPoint;


public class ViewStatisticsView extends RMOSGuiFactory {

	ViewStatisticsPresenter presenter;
	JRadioButtonMenuItem[] radioButtonItems;
	JPanel contentPane;
	ButtonGroup bg;
	int checkBoxY;
	JMenu menu;
	AbstractButton[] btn;
	JMenuBar mb;
	
	public ViewStatisticsView() {
		createView();
		drawChart();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
	}

	private void drawChart() {

		// Create Dataset  
		CategoryDataset dataset = createDataset();  

		//Create chart  
		JFreeChart chart=ChartFactory.createBarChart(  
				"Total weight recycled by machine per week", //Chart Title  
				"Week", // Category axis  
				"Total weight recycled", // Value axis  
				dataset,  
				PlotOrientation.VERTICAL,  
				true,true,false  
				);  

		ChartPanel panel=new ChartPanel(chart); 
		setContentPane(panel); 
	}

	private CategoryDataset createDataset() {  
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();  
		List<WeightDataPoint> data = presenter.fetchWeightGraphDetails();

		if(data.size()>0)
		{
			for(WeightDataPoint val:data)
			{
				dataset.addValue(val.getValue(),val.getRowKey(),val.getColumnKey());
			} 
		}
		
		return dataset;  
	}   

	private void createView() {
		setBounds(100, 100, 450, 300);        
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);  
		setVisible(true); 
		createMenu();
		this.presenter=new ViewStatisticsPresenter(this);
	}

	public void clearSession()
	{
		RMOSGuiFactory.sessionOriginator = new SessionOriginator();
		RMOSGuiFactory.sessionCaretakerObj = new SessionCaretaker();
		sessionOriginator.setCredential(new Credentials("",""));
		RMOSGuiFactory.sessionCaretakerObj.add(RMOSGuiFactory.sessionOriginator.saveStateToMemento());
	}
	
	private void createMenu() {
		menu=new JMenu("Menu");
		mb=new JMenuBar(); 
		btn=new AbstractButton[5];
		btn[0]=new JMenuItem("Home");
		btn[0].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.Home);
			}

		});
		menu.add(btn[0]);
		
		btn[1]=new JMenuItem("Select");
		btn[1].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.SelectMachine);
			}

		});
		menu.add(btn[1]);
		
		btn[2]=new JMenuItem("Add Machine");
		btn[2].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.AddMachine);
			}

		});
		menu.add(btn[2]);
		
		btn[3]=new JMenuItem("View Statistics (table)");
		btn[3].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.ViewStatsTable);
			}
		});
		menu.add(btn[3]);
		
		btn[4]=new JMenuItem("Logout");
		btn[4].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clearSession();
				createRMOSView(RMOSViews.Login);
			}

		});
		menu.add(btn[4]);
	
		mb.add(menu);  
		this.setJMenuBar(mb);		
	}
}
