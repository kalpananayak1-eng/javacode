package programs2;

public class StringFunction2
{

	public static void main(String[] args) 
	{
		String a = "Mobile";
		String b = "Testing";
		
		String L1 = a.toLowerCase();
		System.out.println(L1);
		
		String U1 = b.toUpperCase();
		System.out.println(U1);
		
		boolean b1 = a.equals("mobile");
		System.out.println(b1);

		boolean b2 = b.equalsIgnoreCase("testing");
		System.out.println(b2);
		
		boolean b3 = a.contains("Mobile");
		System.out.println(b3);
	}		
		
	}


