package programs2;

public class StringFunction1
{

	public static void main(String[] args) 
	{
		String str1 = "mobile";
		String str2 = "testing";
		int len = str1.length();
		System.out.println("length of the str1 is 24");
		char firstchar = str1.charAt(5);
		System.out.println(firstchar);
		System.out.println(str1.concat(str2));  //we can also write (str1.concat(testing));
		
	}

}
