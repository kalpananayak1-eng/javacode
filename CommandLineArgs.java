package programs3;

public class CommandLineArgs
{

	public static void main(String[] args)
	{
	
		System.out.println("number of arguments:" + args.length);
		for(int i = 2; i < args.length; i++)
		{
			System.out.println("Argument " + (i + 1) + ":" + args[i]);
		}

	}

}
