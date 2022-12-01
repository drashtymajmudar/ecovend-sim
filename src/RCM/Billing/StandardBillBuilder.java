package RCM.Billing;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import RCM.MaterialWeight;
import RCM.RCM;
import RCM.Transaction;

public class StandardBillBuilder implements BillBuilder
{
    private Bill bill;
 
    public StandardBillBuilder()
    {
        this.bill = new Bill();
    }
 
    public void calculateTotalAmount(RCM rcm, Transaction transObj)
    {
		HashMap<String,Double> lstMaterials = rcm.getAcceptedMaterials();
		double amt=0;
		if(transObj!=null)
		{
			//Calculating total cost
			for(MaterialWeight mw:transObj.getInsertedMaterialWeights())
			{
				if(lstMaterials.containsKey(mw.getInsertedMaterial()))
				{ 
					amt+=lstMaterials.get(mw.getInsertedMaterial())*mw.getWeight();
				}
			}
		}
    	bill.setTotalAmount(amt); 
    }
 
    public void calculateTotalWeight(RCM rcm, Transaction transObj)
    {
    	HashMap<String,Double> lstMaterials = rcm.getAcceptedMaterials();
    	double weight=0;
		if(transObj!=null)
		{
			//Calculating total weight
			for(MaterialWeight mw:transObj.getInsertedMaterialWeights())
			{
				if(lstMaterials.containsKey(mw.getInsertedMaterial()))
				{
					weight+=mw.getWeight();	
				}
			}	
		}
		
		bill.setTotalWeight(weight);
    }
 
    public void calculateMaterialsInserted(RCM rcm, Transaction transObj)
    {
    	HashMap<String,Double> lstMaterials = rcm.getAcceptedMaterials();
    	List<String> materialsInserted=new ArrayList<String>();

		if(transObj!=null)
		{
			//Calculating materials inserted
			for(MaterialWeight mw:transObj.getInsertedMaterialWeights())
			{
				if(lstMaterials.containsKey(mw.getInsertedMaterial()))
				{
					materialsInserted.add(mw.getInsertedMaterial());
				}
			}		
		}
        bill.setMaterialsInserted(materialsInserted);  
    }
 
    public void calculateDate(RCM rcm, Transaction transObj)
    {
    	String date="";
    	DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");  
		LocalDateTime now = LocalDateTime.now();  
		date=dtf.format(now);
        bill.setDate(date);
    }
 
    public Bill getBill(RCM rcm, Transaction transObj)
    {
    	Bill bill = new Bill(); 
    	calculateMaterialsInserted(rcm,transObj);
    	calculateDate(rcm,transObj);
    	calculateTotalAmount(rcm,transObj);
    	calculateTotalWeight(rcm,transObj);
        return this.bill;
    }

	
	
}