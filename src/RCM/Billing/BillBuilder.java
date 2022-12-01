package RCM.Billing;

import RCM.RCM;
import RCM.Transaction;

interface BillBuilder
{
    public void calculateTotalAmount(RCM rcm, Transaction transObj);
    
    public void calculateTotalWeight(RCM rcm, Transaction transObj);
 
    public void calculateMaterialsInserted(RCM rcm, Transaction transObj);
 
    public void calculateDate(RCM rcm, Transaction transObj);
 
    public Bill getBill(RCM rcm, Transaction transObj);

}

