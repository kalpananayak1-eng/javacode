package programs2;

public class CallTiniSu
{
	CallTiniSu()
	{
		System.out.println("My");
	}
}
class Sibani extends CallTiniSu
{
	Sibani()
	{
		super();
		System.out.println("Best");
	}
}
class Shan extends Sibani
{
	Shan()
	{
		super();
		System.out.println("Friend");
	}
}

class Kalpana
{
	
	public static void main(String[] args)
	{
		new Shan();
		

	}

}
