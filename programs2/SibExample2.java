package programs2;

public class SibExample2 
{
	static //SIB
	{
		System.out.println("Static Initialization Block");
	}
	static //SIB
	{
		System.out.println("Static Initialization Block");
	}
	static //SIB
	{
		System.out.println("SIB will execute first then Main Method ");
	}


	public static void main(String[] args)
	{
		System.out.println("Main method");
		

	}

}
