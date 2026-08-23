package module1programs;
import java.util.Arrays;

public class AnagramChecker 
{

	public static void main(String[] args)
	{
		String s1 = "listen";//if we will write capital L and S first letter then it is not anagram because java is case-sensitive.
		String s2 = "silent";
		if (s1.length() != s2.length())
		{
			System.out.println("They are not Anagram");
		}
		else
		{
			char[] c1 = s1.toCharArray();//converts both strings into character arrays c1 and c2 
			char[] c2 = s2.toCharArray();
			Arrays.sort(c1);//listen and silent- sorted arrays become ['e','i','l','n','s','t']
			Arrays.sort(c2);
			if (Arrays.equals(c1,c2))//to check both arrays  r same confirm they r anagram. 
			{
				System.out.println("the given strings are Anagram");
			}
			else
			{
				System.out.println("strings are not Anagram");
			}
			
		}
		

	}

}
