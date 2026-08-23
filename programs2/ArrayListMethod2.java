package programs2;
import java.util.ArrayList;
import java.util.List;

public class ArrayListMethod2
{

	public static void main(String[] args) 
	{
		ArrayList<String> a1 = new ArrayList<String>();
		a1.add("Lucky");
		a1.add("Micky");
		a1.add("Vicky");
		a1.add("Rocky");
		System.out.println("Initial stage names:" + a1);
		
		a1.remove(2);
		System.out.println("removed after names at index 2: " + a1);
		
		ArrayList<String> a2 = new ArrayList<String>();
		a2.add("Siddhi");
		a2.add("Shanu");
		a2.add("Sonali");
		a2.add("Sonu");
		a2.removeAll(a1);
		System.out.println("removeAll after names at index position:"  + a2);
			

	}

}
