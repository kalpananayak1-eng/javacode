package programs3;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.ListIterator;

public class ListInterfaceMethod 
{

	public static void main(String[] args) 
	{
		List<String> name = new ArrayList<String>();
		name.add("sonu");
		name.add("shanvi");
		name.add("sonali");
		name.add("siddhi");
		System.out.println("  names at 1:" + name.get(1));
		
		name.remove(2);
		System.out.println(" after removing names:-" + name);
		
	    System.out.println(" size:" + name.size());
	    
	    System.out.println("  Is name contains mango:-" + name.contains("mango"));
	    ListIterator<String> iterator = name.listIterator();
	    while (iterator.hasNext())
	    {
	    	//System.out.println("after iterator next name is:" );
	    	System.out.println(iterator.next());
	    	

	    }
	    name.clear();
	    System.out.println(" Is name  empty now:-" + name.isEmpty());
		
		
		
		

	}

}
