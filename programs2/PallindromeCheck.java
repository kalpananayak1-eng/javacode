package programs2;

public class PallindromeCheck
{

	public static void main(String[] args)
	{
		
		String input = "WOW";
		String reverse = "";
		for (int i = input.length()-1; i>=0; i--)
		{
			char d = input.charAt(i);
			reverse = reverse + d;
		}
		System.out.println("the input string is :" + input);
		System.out.println("the output string is :" + reverse);
		if (input.equals(reverse))
		{
			System.out.println("it is a Palindrome");
		}
		else
		{
			System.out.println("not a Palindrome");
			
		}
		
		
		}
		

	}


