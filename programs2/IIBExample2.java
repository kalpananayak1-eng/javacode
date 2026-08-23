package programs2;

public class IIBExample2
{
	{
		//IIB
		System.out.println("Instance Initialization Block 1");
	}
		{
			//IIB
			System.out.println("Instance Initialization Block 2");
		}
		{
			//IIB
			System.out.println("Instance Initialization Block 3");
		}
			{
				//IIB
				System.out.println("Instance Initialization Block 4");
			}

	public static void main(String[] args)
	{
		System.out.println("Main Method");
		IIBExample2 i1 = new IIBExample2();
		

	}

}
