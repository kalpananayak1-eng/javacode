package programs3;
import java.util.HashSet;
import java.util.Iterator;

public class hashsetIterator {

	public static void main(String[] args)
	{
		HashSet<String> cities = new HashSet<>();
		cities.add("NEW YORK");
		cities.add("LONDON");
		cities.add("PARIS");
		cities.add("TOKYO");
		Iterator<String> it = cities.iterator();
		System.out.println("Iterating through HashSet");
		while (it.hasNext())
		{
			System.out.println(it.next());
		}
		

	}

}
