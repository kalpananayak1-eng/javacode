package module1programs;
import java.util.Date;
public class StringDateTime
{

	public static void main(String[] args) 
	{
		Date d1 = new Date();//date object d1 represent the current system time
		System.out.println(d1.getTime());
		System.out.println("current_ date and time" + "-" + d1);
		
		Date d2 = new Date(d1.getTime()+(2000*60*60*24*12l));//it calculate a future date by adding this 2000 days....
		System.out.println("future_time" + "-"   +  d2);
		
		Date d3 = new Date(d1.getTime()-(2000*60*60*24*12l));//it calculate a past date by subtracting
		System.out.println("past_time" + "-"   +  d3);
		
	 				
	}

}
