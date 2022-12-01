package RCM;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

import RCM.Billing.BillDetail;

public class RCMPresenter {

	private RCMView view;

	public RCMPresenter(RCMView view) {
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

	public RCM initializeRCM() {

		RCM rcm = new RCM();
		rcm.setMachineId(new Random().nextInt());
		rcm.setLocation("California");
		rcm.setAcceptedMaterials(getMaterialsMenu());
		rcm.setMoneyBalance(100);
		rcm.getBin().setCapacityInWeight(500);
		rcm.getBin().setUsedCapacityInWeight(0);
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");  
		LocalDateTime now = LocalDateTime.now();  
		rcm.getBin().setLastEmptyDateTime(dtf.format(now));
		return rcm;
	}

	public BillDetail createBill(Transaction transObj) {

		BillDetail bill = null;
		HashMap<String,Double> lstMaterials = view.rcmMachine.getAcceptedMaterials();
		double totalCost=0.0;
		double totalWeight=0.0;
		List<String> insertedMaterials=new ArrayList<String>();
		int index;

		if(transObj!=null)
		{
			//Calculating total cost
			for(MaterialWeight mw:transObj.getInsertedMaterialWeights())
			{
				if(lstMaterials.containsKey(mw.getInsertedMaterial()))
				{
					totalCost+=lstMaterials.get(mw.getInsertedMaterial())*mw.getWeight();
					totalWeight+=mw.getWeight();
					insertedMaterials.add(mw.getInsertedMaterial());
				}
			}
			bill=new BillDetail();
			bill.setTotalAmount(totalCost);
			bill.setTotalWeight(totalWeight);
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");  
			LocalDateTime now = LocalDateTime.now();  
			bill.setDate(dtf.format(now));
			bill.setMaterialsInserted(insertedMaterials);

		}
		return bill;
	}

	public boolean updateRCMAmount(boolean isCashSelected) {

		boolean isOutOfBalance;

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

}
