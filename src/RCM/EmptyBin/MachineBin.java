package RCM.EmptyBin;

public class MachineBin {

	String lastEmptyDateTime;
	double capacityInWeight;
	double usedCapacityInWeight;
	
	public void emptyBin()
	{}

	public String getLastEmptyDateTime() {
		return lastEmptyDateTime;
	} 

	public void setLastEmptyDateTime(String lastEmptyDateTime) {
		this.lastEmptyDateTime = lastEmptyDateTime;
	}
	
	public double getCapacityInWeight() {
		return capacityInWeight;
	}
	
	public void setCapacityInWeight(double capacityInWeight) {
		this.capacityInWeight = capacityInWeight;
	}
	
	public void setUsedCapacityInWeight(double usedCapacityInWeight) {
		this.usedCapacityInWeight = usedCapacityInWeight;
	}
	
	public double getUsedCapacityInWeight() {
		return usedCapacityInWeight;
	}
}
