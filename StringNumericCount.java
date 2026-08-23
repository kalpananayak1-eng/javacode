package module1programs;

public class StringNumericCount
{
	static int countofAlpha=0;
	static int countofNumeric=0;

	public static void main(String[] args)
	{
		String input = "kalpana 2018 htrhj";
		char [] c1 = input.toCharArray();
		
		for(int i=0;i<input.length();i++)
		{
			
			if (Character.isAlphabetic(c1[i]))
			{
				countofAlpha++;
			}
			if (Character.isDigit(c1[i]))
			{
				countofNumeric++;
			}
		}
		System.out.println("lengthof the given string:" + input.length());
		System.out.println("count of alphabet:" + countofAlpha);
		System.out.println("countofnumeric:" +  countofNumeric);
	}
}
		
		