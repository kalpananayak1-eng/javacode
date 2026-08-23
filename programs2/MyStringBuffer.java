package programs2;
import java.lang.String;
import java.lang.StringBuffer;

public class MyStringBuffer 
{

	public static void main(String[] args) 
	{
		StringBuffer sb = new StringBuffer("Shanvi  ");
		sb.append("siddhi ");
		System.out.println(" after append  " + sb);
		
		sb.insert(2,"om");
		System.out.println(" after insert " + sb);
		
		sb.replace(3, 4,"sonu  ");
		System.out.println("after replace  " + sb);

		sb.delete(1 ,3);
		System.out.println("after delete   " + sb);

		sb.reverse();
		System.out.println(" after reverse  " + sb);

		System.out.println("length:" + sb.length());
		System.out.println("capacity:" + sb.capacity());
		
	

	}

}
