package programs2;
import java.util.Arrays;
import java.util.Date;

public class DateTimeYear
{

	public static void main(String[] args)
	{
		String input = "10 march 2026 20 53 46";
		String[] DateFormat = input.split(" ");
		System.out.println(Arrays.toString(DateFormat));
		for (int i =0; i < DateFormat.length -5 ; i++)
		{
			System.out.println("todays date is;" +DateFormat[0]);
			System.out.println("month  is;" +DateFormat[1]);
			System.out.println("year  is;" +DateFormat[2]);
			System.out.println("hour is;" +DateFormat[3]);
			System.out.println("min is;" +DateFormat[4]);
			System.out.println("sec is;" +DateFormat[5]);	
			
		}  
		
	

	}

}
