package programs2;
import java.util.ArrayList;
import java.util.List;

public class ArrayListMethod3
{

	public static void main(String[] args) 
	{
		ArrayList<Integer> numbers = new ArrayList<>();
		System.out.println("starting arraylist: " + numbers);
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		System.out.println("after adding :" + numbers);
		
		 int size = numbers.size();
		 System.out.println("size of ArrayList:" + size);
		 
		 int element = numbers.get(1);
		 System.out.println("Element at  index 1 position is:"  + element);
		 
		 boolean b2 = numbers.contains(30);
			System.out.println("if list contains 30 result is:" + b2);
			
			boolean b3 = numbers.contains(100);
			System.out.println("if list contains 100 result is:" + b3);
			
			
			
		 
		

	}

}
