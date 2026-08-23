package programs3;
import java.util.ArrayList;
import java.util.Iterator;

public class RemoveNull1
{

	public static void main(String[] args)
	{
		ArrayList a1 = new ArrayList();
		a1.add("baby");
		a1.add("yash");
		a1.add(null);
		a1.add("aakash");
		a1.add("aadya");
		a1.add(null);
		a1.add("aahan");
		System.out.println("elements of a1:"  + a1);
		Iterator itr = a1.iterator();
		while(itr.hasNext())
		{
			if(itr.next() == null)
			{
				itr.remove();
			}
		}
		System.out.println("elements of a1:"  + a1);
		
		

	}

}
