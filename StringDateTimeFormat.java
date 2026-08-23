package module1programs;
import java.util.Date;

public class StringDateTimeFormat
{

	public static void main(String[] args) 
	{
		Date d1 = new Date();//date object d1 represent the current system time
		System.out.println(d1.getTime());
		System.out.println("current_ date and time" + "-" + d1);
		
		Date d2 = new Date(d1.getTime()+(2000*60*60*24*12l));//it calculate a future date by adding this 2000 days....
		System.out.println("future_time" + "-"   +  d2);
		String s1 = d2.toString();
		String month = s1.substring(4, 7);
		String date = s1.substring(8, 10);
		String hour = s1.substring(11, 13);
		String min = s1.substring(14, 16);
		String sec = s1.substring(17, 19);
		String year = s1.substring(s1.length() - 4 );
		
		String format1 = date.concat(month).concat(year);
		System.out.println(format1);
		String format2 = date.concat("-").concat(month).concat("-").concat(year);
		System.out.println(format2);
		
		String format3 = date.concat("/").concat(month).concat("/").concat(year);
		System.out.println(format3);	
		
		Date d3 = new Date(d2.getTime()-(2000*60*60*24*12l));//it calculate a past date by subtracting
		System.out.println("past_time" + "-"   +  d3);
		
		String s2 = d3.toString();
		String month2 = s2.substring(4, 7);
		String date2 = s2.substring(8, 10);
		String hour2 = s2.substring(11, 13);
		String min2 = s2.substring(14, 16);
		String sec2 = s2.substring(17, 19);
		String year2 = s2.substring(s2.length() - 4 );
		
		String format6 = date2.concat(month2).concat(year2);
		System.out.println(format6);
		
		String format4 = date2.concat("/").concat(month2).concat("/").concat(year2);
		System.out.println(format4);
		String format5 = date2.concat("-").concat(month2).concat("-").concat(year2);
		System.out.println(format5);	

	}

}
