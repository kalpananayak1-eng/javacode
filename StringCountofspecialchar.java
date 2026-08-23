package module1programs;

public class StringCountofspecialchar
{
	static int countofAlpha=0;
	static int countofspecialchar=0;
	static int countofnumeric=0;
	static int countofspace=0;
	public static void main(String[] args)
	{
		String input = " kalpana.nayak1@gmail.com";//initializes string value 
		char [] c1 = input.toCharArray();
		
		for(int i=0;i<input.length();i++)
		{
			
			if (Character.isAlphabetic(c1[i]))
			{
				countofAlpha++;
			}
			
			if (Character.isDigit(c1[i]))
			{
				countofnumeric++;
			}
			if (Character.isWhitespace(c1[i]))
			{
				countofspace++;
				
			}
		
		}
		System.out.println("length of  the given string ->"  + input.length());
		System.out.println("the number of alphabets in the string is:" + countofAlpha);
		System.out.println("the number of spaces in the string is:" + countofspace);
		System.out.println("the number of numeric in the string is:" + countofnumeric);
		
		countofspecialchar = input.length() - (countofAlpha+countofspace+countofnumeric);
		System.out.println("countofspecialchar ->" + countofspecialchar);
		

	}

}
