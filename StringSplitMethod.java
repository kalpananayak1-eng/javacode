package module1programs;

import java.util.Arrays;

public class StringSplitMethod 
{

	public static void main(String[] args)
	{
		String s = "";
		boolean b1 = s.isEmpty();//it returns true becoz string length is 0.
		boolean b2 = s.isBlank();//it returns true becoz empty string
		System.out.println(b1);
		System.out.println(b2);
		
		String s1 = "kalpana@gmail.com  kalpana biswal" ;
		String [] sp =  s1.split("");//splits the string in empty string which results an array
		System.out.println("words after splitting");
		System.out.println(Arrays.toString(sp));

	}

}
