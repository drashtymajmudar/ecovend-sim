package RMOS;

public class SessionOriginator {
	private Credentials credObj;

	public void setCredential(Credentials ob){
		this.credObj = ob;
	}

	public Credentials getCredential(){
		return credObj;
	}

	public SessionMemento saveStateToMemento(){
		return new SessionMemento(credObj);
	}

	public void getStateFromMemento(SessionMemento memento){
		credObj = memento.getSessionMemento();
	}
}