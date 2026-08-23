package module1programs;

public class AlphabetChecksStrings
{
	static int countofAlpha=0;

	public static void main(String[] args) 
	{
		String input = "Book";//initializes string value is book.
		char [] c1 = input.toCharArray();
		
		for(int i=0;i<input.length();i++)
		{
		boolean b1 = Character.isAlphabetic(c1[i]);//this method checks if the character is an alphabet book and it returns true each time. has/isAlphabetic it is always boolean
		System.out.println(b1);
		    if(b1== true)//if b1 is true countofAlpha is incremented
		    {
		    	countofAlpha++;
		    }
		}
		System.out.println(countofAlpha);
		if(countofAlpha==input.length())
		{
			System.out.println("string contains only alphabets");
		}
		else
		{
			System.out.println("Non-Alphabetic string");
		}
	}
}

		
				
		    
		
		

	
