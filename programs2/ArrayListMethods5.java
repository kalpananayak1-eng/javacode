package programs2;
import java.util.ArrayList;
import java.util.ListIterator;
public class ArrayListMethods5
{
	public static void main(String[] args)
	{
		ArrayList<String> a1= new ArrayList<String>();
		a1.add("Lucky");
		a1.add("Micky");
		a1.add("Vicky");
		a1.add("Rocky");
		System.out.println(a1);
		
		ListIterator<String> itr = a1.listIterator();
		System.out.println("forward iteration using ListIterator");
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		System.out.println("Backword Iteration using ListIterator");
		while(itr.hasPrevious())
		{
			System.out.println(itr.previous());
		}
		itr.set("pooja");
		System.out.println("after setting :" + a1);
		
		
		a1.remove(0);
		System.out.println("after removeing of index 0:" + a1);
		
		a1.add("kalpana");
		System.out.println("after added:" + a1);		

	}

	}
