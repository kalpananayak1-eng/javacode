package programs2;

public class StringReverse 
{

	public static void main(String[] args)
	{
		String c = "College";
		System.out.println(c.substring(1));//it will display  start index position to end index position.
		System.out.println(c.substring(1,4));// it is end index - 1 = 4 - 1 =3;
		
		String input = "College";
		String reverse = " ";
		for (int i = input.length()-1; i>=0; i--)
		{
			char d = input.charAt(i);
			reverse = reverse + d;
		}
		System.out.println("the input string is :" + input);
		System.out.println("the output string is :" + reverse);
		
		}
			

	}


