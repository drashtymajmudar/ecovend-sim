package RCM.Billing;

import java.util.List;

public interface BillInterface {

	public void setTotalWeight(double totalWeight);
	public void setTotalAmount(double totalAmount);
	public void setMaterialsInserted(List<String> materialsInserted);
	public void setDate(String date);
}