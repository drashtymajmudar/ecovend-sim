package RCM.Billing;

import java.util.HashMap;
import java.util.List;

public class BillDetail {
	private List<String> materialsInserted;
	private double totalWeight;
	private double totalAmount;
	private String date;
	
	public String getDate() {
		return date;
	}
	
	public List<String> getMaterialsInserted() {
		return materialsInserted;
	}
	
	public double getTotalWeight() {
		return totalWeight;
	}
	
	public double getTotalAmount() {
		return totalAmount;
	}
	
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	
	public void setTotalWeight(double totalWeight) {
		this.totalWeight = totalWeight;
	}
	
	public void setMaterialsInserted(List<String> materialsInserted) {
		this.materialsInserted = materialsInserted;
	}
	
	public void setDate(String date) {
		this.date = date;
	}
	
}
