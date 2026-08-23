package module1programs;

public class AllAccessSpecifier
{
	public static int a = 20;
	protected static int b = 40;
	static int c = 60;
	private static int d = 80;

	public static void main(String[] args)
	{
		AllAccessSpecifier a1 = new AllAccessSpecifier();
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		

	}

}
