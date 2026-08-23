package exam;
import java.util.ArrayList;
import java.util.ListIterator;

public class ListTraversalForward
{
	
	public static void main(String[] args) 
	{
		ArrayList<String> a1 = new ArrayList<String>();
		a1.add("ram");
		a1.add("sita");
		a1.add("gita");
		ListIterator<String> itr = a1.listIterator();
		System.out.println("forward direction");
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		System.out.println("backword direction");
		while(itr.hasPrevious())
		{
			System.out.println(itr.previous());
		}
	
		
		
	
		
		

	}

}
