package exam;

public class Test1 {

	public static void main(String[] args) 
	{
		String n = "madavi";
		String reverse = "";
		for(int i=n.length()-1;i>=0;i--)
		{
		 
		 reverse = reverse + n.charAt(i);
		 System.out.println("original:" + n);
		 System.out.println("reversed:" + reverse);
			
		}

	}

}
