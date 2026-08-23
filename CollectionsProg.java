package programs3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collection;

public class CollectionsProg
{
	public static void main(String[] args) 
	{
		Collection<Double> c1 = new ArrayList<Double>();
		c1.add(40.4);
		c1.add(50.4);
		c1.add(20.66);
		c1.add(20.44);
		c1.add(70.6);
		System.out.println("Collection after adding elements:"  + c1);
		System.out.println("size of the collection:-" + c1.size());
		Collection<Double> c2 = new ArrayList<Double>();
		c2.add(100.0);
		c2.addAll(c1);
		System.out.println("collection c2 after addAll(c1):" + c2);
		System.out.println("Does c1 contain 11.07" + c1.contains ( 11.07));
		System.out.println("does c2 contain all elements of c1:-" + c2.containsAll(c1));
		System.out.println("is c1 empty:-" + c1.isEmpty());
		Iterator<Double> iterator = c1.iterator();
		System.out.println("Elements using iterator");
		while (iterator.hasNext())
		{
			System.out.println(iterator.next() + " ");
		}
		System.out.println();
		c1.remove(20.66);
		System.out.println("Collection after removing :-"  + c1);
		c2.removeAll(c1);
		System.out.println("Collection  c2 after removeAll: "  + c2);
		System.out.println("is c1 equal to c2 :-"  + c1.equals(c2));
		 c1.clear();
		 System.out.println("Collection after clear elements:"  + c1);
		 System.out.println("is c1 empty  after clear elements:-"  + c1.isEmpty());
		 	

	}

}
