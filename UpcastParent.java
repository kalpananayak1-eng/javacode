package module1programs;
import java.util.ArrayList;
import java.util.Collection;

public class UpcastParent {
	void Tree()//parent to console
	{
		System.out.println("parent");
	}
}
class Plant extends UpcastParent
{
	void Child()//child to console
	{
		System.out.println("child");
	}


	public static void main(String[] args) 
	{
		UpcastParent p = new  Plant();//plant object is created but assign to a reference variable of UpcastParent means parent.
		p.Tree();//calls the tree method which print parent.
		
		//p.Child();//here child method is not part of UpcastParent 
		
		
	}

}
