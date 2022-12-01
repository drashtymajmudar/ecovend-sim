package RMOS.ViewStatisticsTable;

import java.awt.EventQueue;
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


public class ViewStatisticsViewTable extends RMOSGuiFactory {

	ViewStatisticsPresenter presenter;
	JRadioButtonMenuItem[] radioButtonItems;
	JPanel contentPane;
	ButtonGroup bg;
	int checkBoxY;
	JMenu menu;
	AbstractButton[] btn;
	JMenuBar mb;
	
	public ViewStatisticsViewTable() {
		createView();
		drawTable();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
	}

	private void drawTable() {

		List<WeightDataPoint> lstData = presenter.fetchWeightGraphDetails();
		String[][] data = new String[lstData.size()][lstData.size()];

		for(int i=0;i<lstData.size();i++)
		{
			data[i][0]= lstData.get(i).getRowKey(); //rcmid 
			data[i][1]= Double.toString(lstData.get(i).getValue()); //wei 
			data[i][2]= lstData.get(i).getColumnKey(); //week
		} 

		String[] column={"RCM ID","WEIGHT RECYCLED","WEEK NUMBER"};         
		JTable jt=new JTable(data,column);    
		jt.setEnabled(false);

		jt.setBounds(30,40,200,300);          
		JScrollPane sp=new JScrollPane(jt);    
		setContentPane(sp);
	}

	private CategoryDataset createDataset() {  
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();  
		List<WeightDataPoint> data = presenter.fetchWeightGraphDetails();

		for(WeightDataPoint val:data)
		{
			dataset.addValue(val.getValue(),val.getRowKey(),val.getColumnKey());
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
		
		btn[1]=new JMenuItem("Select machine");
		btn[1].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.SelectMachine);
			}
		});
		menu.add(btn[1]);
		
		btn[2]=new JMenuItem("Add machine");
		btn[2].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.AddMachine);
			}

		});
		menu.add(btn[2]);
		
		btn[3]=new JMenuItem("View Statistics (graph)");
		btn[3].addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				createRMOSView(RMOSViews.ViewStatsGraph);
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
