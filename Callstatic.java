package module1programs;

public class Callstatic
{
	static void add()
	{
		int a=10;
		int b=30;
		int sum=a+b;
		System.out.println(sum);
	}


	public static void main(String[] args)
	{
		System.out.println("call static method");
		add();
		

	}

}
