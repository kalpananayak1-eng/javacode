package module1programs;

public class OverrideFinal
{
	final void login()//final keyword prevents the method from being overridden;
	{
		System.out.println("login using mobile no");
	}
}
class override2 extends OverrideFinal
{
	void loginwith()//final can not overridden;
	{
		System.out.println("login with password");
	}


	public static void main(String[] args) 
	{
		override2 f= new override2();
		f.loginwith();
		f.login();
		
		

	}

}
