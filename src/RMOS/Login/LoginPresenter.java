package RMOS.Login;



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
		
		return true;
	}

}