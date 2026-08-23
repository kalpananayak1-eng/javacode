package programs2;

public class StringMatchesRegex 
{

	public static void main(String[] args)
	{
		
		String url = "https://idfcfirstbank-cd.my.site.com/";
		boolean b1 = url.matches("https(.*)");//it will match if it is true then output is true otherwise false
		System.out.println(b1);
		
		String c = "Kalpana";
		String c1 = c.replace('a', 'A');//it will replace small a to capital A
		System.out.println(c1);
		
		String seq = "kalpana sanjay";
		String k = seq.replace("kalpana", "biswal");//replace (char oldChar,char newChar);
		System.out.println(k);
		
		String r = "kalpana.nayak1@gmail.com";
		String c2 = r.replaceAll("@", "biswal");//replaceAll(string reGex,string replacement)
		System.out.println(c2);
		

	}

}
