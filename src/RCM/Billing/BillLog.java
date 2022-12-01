package RCM.Billing;

public class BillLog {
	private int machine_id;
	private float weight;
	private String date;
	
	public BillLog(int machine_id, float weight, String date) {
		super();
		this.machine_id = machine_id;
		this.weight = weight;
		this.date = date;
	}

	private class BillLogMemento
	{
		private int machine_id;
		private float weight;
		private String date;
		
		public BillLogMemento(int machine_id,float weight,String date){
			this.machine_id = machine_id;
			this.weight = weight;
			this.date=date;
		}
	}
}
