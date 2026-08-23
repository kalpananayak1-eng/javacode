package programs2;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class ArrayListMethods4 
{

	public static void main(String[] args)
	{
		ArrayList<String> a1 = new ArrayList<String>();
		a1.add("Lucky");
		a1.add("Micky");
		a1.add("Vicky");
		a1.add("Rocky");
		System.out.println("Initial stage names:" + a1);
		
		Iterator<String> itr = a1.iterator();
		while (itr.hasNext()) //inside the loop it retrieves the next name in the list and will print a new line print all 4 names
		{
			System.out.println(itr.next());
		}
		
	}

}
