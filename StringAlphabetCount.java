package module1programs;

public class StringAlphabetCount
{
	static int countofAlpha=0;

	public static void main(String[] args)
	{
		String input = "Kalpana 2018 Biswal";//initializes string value 
		char [] c1 = input.toCharArray();
		
		for(int i=0;i<input.length();i++)
		{
			
			if (Character.isAlphabetic(c1[i]))
			{
				countofAlpha++;
			}
		
		}
		System.out.println("length of  the given string ->"  + input.length());
		System.out.println("the number of alphabets in the string is:" + countofAlpha);
		
	}

}
