package programs3;

public class AsciiValueOfApple
{

	public static void main(String[] args)
	{
		String v1 = "Apple";
		int hash = v1.hashCode();
		System.out.println("value of apple:" + hash);
		String v2 = "orange";
		int hash2 = v2.hashCode();
		System.out.println("value of orange:" + hash2);

	}

}
