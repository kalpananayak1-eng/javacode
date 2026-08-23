package programs2;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class ArrayListMethod1
{

	public static void main(String[] args)
	{
		ArrayList<Integer> numbers = new ArrayList<>();
		System.out.println("starting arraylist: " + numbers);
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		System.out.println("after adding :" + numbers);
		
		numbers.add(1, 15);
		System.out.println("after adding 15 at index 1:"  + numbers);
		
		System.out.println("size of the ArrayList:" + numbers.size());
		
		int element = numbers.get(2);
		System.out.println("Element after  index 2:"  + element);
		
		numbers.set(2, 25);
		System.out.println("after setting element at index 2 to 25:" + numbers);
		
		boolean b2 = numbers.contains(30);
		System.out.println("if list contains 30:" + b2);
		
		boolean b3 = numbers.contains(100);
		System.out.println("if list contains 100:" + b3);
		
		int index = numbers.indexOf(15);
		System.out.println("index of 15:" + index);
		
		numbers.remove(0);
		System.out.println("after removeing element at index 0:" + numbers);
		
		System.out.println("iterating using iterator:");
		
		Iterator<Integer> iterator = numbers.iterator(); //returns an iterator over elements in the list in proper sequence
		while (iterator.hasNext())
		{
			System.out.println(iterator.next() + " ");
		}
		System.out.println();
		
		numbers.clear();
		System.out.println("after clearing all elements:" + numbers);
		
		System.out.println("size after clear:"  + numbers.size());
		
	}

}
