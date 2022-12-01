package RCM.Billing;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class Bill implements BillInterface
{
	private List<String> myMaterialsInserted;
	private double totalWeight;
	private double totalAmount;
	private String myDate;
	
	public void setTotalWeight(double weight) {
		totalWeight=weight;
	}

	public void setTotalAmount(double amount) {
		totalAmount=amount;
	}

	public void setMaterialsInserted(List<String> materialsInserted) {
		myMaterialsInserted=materialsInserted;
	}

	public void setDate(String date) {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");  
		LocalDateTime now = LocalDateTime.now();  
		date=dtf.format(now);
		myDate=date;
	}
	
	public String getDate() {
		return myDate;
	}
	
	public List<String> getMaterialsInserted() {
		return myMaterialsInserted;
	}
	
	public double getTotalWeight() {
		return totalWeight;
	}
	
	public double getTotalAmount() {
		return totalAmount;
	}
	
	
}

