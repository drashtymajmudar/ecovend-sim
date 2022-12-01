package RMOS;

public class SessionMemento {
	private Credentials credentialObj;
	public SessionMemento(Credentials obj){
	      this.credentialObj = obj;
	   }

	   public Credentials getSessionMemento(){
	      return credentialObj;
	   }	
}
