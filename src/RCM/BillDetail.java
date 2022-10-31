package RCM;

import java.util.HashMap;
import java.util.List;

public class BillDetail {
	private List<String> materialsInserted;
	private double totalWeight;
	private double totalAmount;
	
	public List<String> getMaterialsInserted() {
		return materialsInserted;
	}
	public void setMaterialsInserted(List<String> materialsInserted) {
		this.materialsInserted = materialsInserted;
	}
	public double getTotalWeight() {
		return totalWeight;
	}
	public void setTotalWeight(double totalWeight) {
		this.totalWeight = totalWeight;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
		
}
