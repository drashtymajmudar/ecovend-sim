package RCM;

import java.util.ArrayList;
import java.util.List;


public class Transaction {

	 private ArrayList<MaterialWeight> insertedMaterialWeights;
	 private Money selectedMoneyType;
	
	public Money getSelectedMoneyType() {
		return selectedMoneyType;
	}
	public void setSelectedMoneyType(Money selectedMoneyType) {
		this.selectedMoneyType = selectedMoneyType;
	}
	public ArrayList<MaterialWeight> getInsertedMaterialWeights() {
		return insertedMaterialWeights;
	}
	public void setInsertedMaterialWeights(ArrayList<MaterialWeight> insertedMaterialWeights) {
		this.insertedMaterialWeights = insertedMaterialWeights;
	}
	
}

