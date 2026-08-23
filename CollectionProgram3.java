package programs3;
import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;

public class CollectionProgram3
{

	public static void main(String[] args)
	{
		Set s1 = new HashSet();
		
		s1.add("apple");
		s1.add("orange");
		s1.add("litchi");
		s1.add("jamun");
		//System.out.println( s1 );
		System.out.println("adding elements to the Set:" + s1);
		
		System.out.println("Is Set empty?:" + s1.isEmpty());
		System.out.println("size of  the Set:" + s1.size());
		System.out.println("Does set contain litchi ?:" + s1.contains("litchi"));
		System.out.println("Does set contain mango ?:" + s1.contains("mango"));
		System.out.println("remove jamun:" + s1.remove("jamun"));
		System.out.println("remove mango:" + s1.remove("mango"));
		System.out.println("set after removal :" + s1);
		Iterator<String> itr = s1.iterator();
		while(itr.hasNext())
		{
			System.out.println("Element:" + itr.next() + " ");
		}
		System.out.println("clearing the set:" );
		s1.clear();
		System.out.println("size after clearing:" + s1.size());
		System.out.println("Is set empty?:" + s1.isEmpty());
		
		
		
		

	}

}
