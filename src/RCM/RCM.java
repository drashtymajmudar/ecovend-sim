package RCM;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;

import RCM.Billing.Bill;
import RCM.EmptyBin.MachineBin;

public class RCM {
	private int machineId;
	private String location;
	private HashMap<String,Double> acceptedMaterials;

	private double moneyBalance;
	private Bill currentBill;
	private MachineBin bin;

	public void setMachineId(int machineId) {
		this.machineId = machineId;
	}

	public void setLocation(String location) {
		if(location!=null && location!="")
		{
			this.location = location;
		}
	}

	public void setAcceptedMaterials(HashMap<String,Double> acceptedMaterials) {
		if(acceptedMaterials!=null && acceptedMaterials.size()>0 )
		{
			this.acceptedMaterials = acceptedMaterials;
		}
		else
		{
			this.acceptedMaterials = acceptedMaterials;
		}
	}

	public void setMoneyBalance(double moneyBalance) {
		this.moneyBalance = moneyBalance;
	}
	public RCM() {
		super();
		bin=new MachineBin();
	}

	public MachineBin getBin() {
		return bin;
	}

	public void setBin(MachineBin bin) {
		this.bin = bin;
	}

	public void setCurrentBill(Bill currentBill) {
		this.currentBill = currentBill;
	}

	public String getLocation() {
		return location;
	}

	public int getMachineId() {
		return machineId;
	}
	public HashMap<String,Double> getAcceptedMaterials() {
		return acceptedMaterials;
	}
	public Bill getCurrentBill() {
		return currentBill;
	}
	public double getMoneyBalance() {
		return moneyBalance;
	}



}


