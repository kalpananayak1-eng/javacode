package programs3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicate2
{

	public static void main(String[] args) 
	{
		List l1 = new ArrayList();
		l1.add(600);
		l1.add(500);
		l1.add(600);
		l1.add(300);
		l1.add(50);
		l1.add(40);
		l1.add(50);
		System.out.println("element of the list is:" +l1);
		
		Set s1 = new HashSet(l1);
		System.out.println("element of the list remove  duplicates:" +s1);
		
		

	}

}
