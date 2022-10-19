package Login;

public class LoginPresenter {

	private LoginView loginView;
	
	public LoginPresenter(LoginView loginView) {
		super();
		this.loginView = loginView;
		
	}
	
	public boolean login(LoginModel model)
	{
		ILoginValidator loginValidator = new DatabaseLoginValidator();
		return loginValidator.fetchLoginDetail(model);
				
	}
}

interface ILoginValidator
{
	boolean fetchLoginDetail(LoginModel model);
}

class DatabaseLoginValidator implements ILoginValidator{

	@Override
	public boolean fetchLoginDetail(LoginModel model) {
		
		return true;
	}

}