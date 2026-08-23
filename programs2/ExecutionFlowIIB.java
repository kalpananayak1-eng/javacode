package programs2;

public class ExecutionFlowIIB 
{
	static //SIB
	{
		System.out.println("Static Initialization Block");
	}
	{ //IIB
		System.out.println("Instance Initialization Block");
	}
	ExecutionFlowIIB()//constructor
	{
		System.out.println("this is a constructor");
	}
	
	public static void main(String[] args) 
	{
		System.out.println("Main Method");
		ExecutionFlowIIB i1 = new ExecutionFlowIIB();//here object creation // both will execute IIB and Constructor
		

	}

}
