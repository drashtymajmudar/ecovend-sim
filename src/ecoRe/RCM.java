package ecoRe;


import java.time.LocalDate;
import java.util.HashMap;

import RCM.BillDetail;

public class RCM {
 private int machineId;
 private String location;
 private HashMap<String,Double> acceptedMaterials;
 private double capacityInWeight;
 private double usedCapacityInWeight;
 private LocalDate lastEmptyDateTime; 
 private double moneyBalance;
 private BillDetail currentBill;
 
// //state variables:
// private boolean isSelectionEnabled;
// public boolean isSelectionEnabled() {
//	return isSelectionEnabled;
//}
//public void setSelectionEnabled(boolean isSelectionEnabled) {
//	this.isSelectionEnabled = isSelectionEnabled;
//}
//public boolean isInsertionEnabled() {
//	return isInsertionEnabled;
//}
//public void setInsertionEnabled(boolean isInsertionEnabled) {
//	this.isInsertionEnabled = isInsertionEnabled;
//}
//public boolean isMoneyEnabled() {
//	return isMoneyEnabled;
//}
//public void setMoneyEnabled(boolean isMoneyEnabled) {
//	this.isMoneyEnabled = isMoneyEnabled;
//}
//public boolean isMachineOn() {
//	return isMachineOn;
//}
//public void setMachineOn(boolean isMachineOn) {
//	this.isMachineOn = isMachineOn;
//}
//private boolean isInsertionEnabled;
// private boolean isMoneyEnabled;
// private boolean isMachineOn;

public int getMachineId() {
	return machineId;
}
public void setMachineId(int machineId) {
	this.machineId = machineId;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
public HashMap<String,Double> getAcceptedMaterials() {
	return acceptedMaterials;
}
public void setAcceptedMaterials(HashMap<String,Double> acceptedMaterials) {
	this.acceptedMaterials = acceptedMaterials;
}
public double getCapacityInWeight() {
	return capacityInWeight;
}
public void setCapacityInWeight(double capacityInWeight) {
	this.capacityInWeight = capacityInWeight;
}
public double getUsedCapacityInWeight() {
	return usedCapacityInWeight;
}
public void setUsedCapacityInWeight(double usedCapacityInWeight) {
	this.usedCapacityInWeight = usedCapacityInWeight;
}
public LocalDate getLastEmptyDateTime() {
	return lastEmptyDateTime;
}
public void setLastEmptyDateTime(LocalDate lastEmptyDateTime) {
	this.lastEmptyDateTime = lastEmptyDateTime;
}
public double getMoneyBalance() {
	return moneyBalance;
}
public void setMoneyBalance(double moneyBalance) {
	this.moneyBalance = moneyBalance;
}
public BillDetail getCurrentBill() {
	return currentBill;
}
public void setCurrentBill(BillDetail currentBill) {
	this.currentBill = currentBill;
}
 
}


