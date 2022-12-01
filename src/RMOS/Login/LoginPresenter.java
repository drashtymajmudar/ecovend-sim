package RMOS.Login;

import java.util.HashMap;

public class LoginPresenter {

	private LoginView view;

	public LoginPresenter(LoginView view) {
		super();
		this.view = view;
	}
	

	public boolean login(LoginModel model)
	{
		ILoginValidator loginValidator = new DatabaseLoginValidator();
		return loginValidator.fetchLoginDetail(model);			
	}

}

class DatabaseLoginValidator implements ILoginValidator{

	@Override
	public boolean fetchLoginDetail(LoginModel model) {
		
		HashMap<String,String> loginMap = new HashMap<String,String>();
		loginMap.put("test", "test");
		loginMap.put("abc","abc");
		
		if(loginMap.get(model.getUsername()).equals(model.getPassword()))
		{
			return true;
		}
		else
		{
			return false;
		}
	}

}
