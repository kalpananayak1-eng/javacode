package module1programs;

public class Amazon2This
{

	public Amazon2This(String a)
	{
		System.out.println("Ist cons");
		
		
	}
	public Amazon2This(int a,String b)
	{
		this("GrotechMind");
		System.out.println("2nd cons");
		
		
	}
	public Amazon2This()
	{
		this(20,"kalpana");
		System.out.println("3rd cons");
		
		
	}
	public Amazon2This(int g)
	{
		this();
		System.out.println("4th cons");	
	}

	public static void main(String[] args)
	{
		new Amazon2This(20);
		new Amazon2This(20,"kalpana");

	}

}
