package programs3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MethodsOfCollections
{
	
	public static void main(String[] args)
	{
		ArrayList c1 = new ArrayList();
		c1.add(66);
		c1.add(44);
		c1.add(22);
		c1.add(88);
		c1.add(44);
		c1.add(60);
		System.out.println("original list:" + c1);
		
		Collections.sort(c1);
		System.out.println("sorted list:" + c1);
		
		Collections.reverse(c1);
		System.out.println("reversed list:" + c1);
		
		System.out.println("maximum of list:" + Collections.max(c1));
		
		System.out.println("minimum of list:" + Collections.min(c1));
		System.out.println(Collections.frequency(c1,44));
		
		
		

	}

}
