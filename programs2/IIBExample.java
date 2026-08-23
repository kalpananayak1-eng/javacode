package programs2;

public class IIBExample
{
	{
	//IIB
	System.out.println("Instance Initialization Block");
}
	{
		//IIB
		System.out.println("Instance Initialization Block");
	}


	public static void main(String[] args)
	{
		System.out.println("Main Method");
		IIBExample i1 = new IIBExample();
		
	}

}
