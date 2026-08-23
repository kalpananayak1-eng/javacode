package programs3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class ListToSetConversion4
{

	public static void main(String[] args)
	{
		List name = new ArrayList();
		name.add("sonu");
		name.add("shanvi");
		name.add("sonali");
		name.add("siddhi");
		name.add("sonu");
		System.out.println("using list element is:" + name);
		
		Set s1 = new HashSet(name);
		System.out.println("using set element is :" + s1);
		
	

	}

}
