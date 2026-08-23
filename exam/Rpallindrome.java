package exam;

public class Rpallindrome 
{

	public static void main(String[] args) 
	{
		String n = "madam";
		String reverse = "";
		for(int i=n.length()-1;i>=0;i--)
		{
			reverse =reverse + n.charAt(i);
		}
		System.out.println(reverse);
		if(n.equals(reverse))
		{
			System.out.println("it is pallindrome");
		}
		else
			System.out.println("it is not pallindrome");
	}
}
	



