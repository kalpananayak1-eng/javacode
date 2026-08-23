package programs2;
import java.lang.String;
import java.lang.StringBuilder;

public class MyStringBuilder1
{
	public static void main(String[] args) 
	{
		StringBuilder sb = new StringBuilder("Sanjay ");
		System.out.println("stage1 StringBuilder: " + sb);
		
		sb.append(" kalpana ");
		System.out.println("append after: " + sb);
		
		sb.insert(6," Life ");
		System.out.println("insert after:" + sb);
		
		sb.replace(6, 13," Awesome ");
		System.out.println("replace after :" +sb);
		
		sb.delete(8, 15);
		System.out.println("delete after:" + sb);
		
		sb.reverse();
		System.out.println("reverse after:" + sb);
	
		
		String sub = sb.substring(2);
		System.out.println("substring after:" + sub);
		
		int len = sb.length();
		System.out.println("length after:" + len);
		
		int cap = sb.capacity();
		System.out.println("capacity after:" + cap);
		
		char firstchar = sb.charAt(2);
		System.out.println("character at index 2:" + firstchar );
		

	}

}
