package module1programs;

public class OverrideGrand 
{
	void display()
	{
		System.out.println("Grandparent's display method");
	}
}
class parent extends OverrideGrand
{
	void display()
	{
		System.out.println("parents display method");
	}
}
class child1 extends parent
{
	void display()
	{
		System.out.println("child1 display method");
	}
}
class child2 extends child1
{
	
	void display()
	{
		System.out.println("child2 display method");
	}


	public static void main(String[] args) 
	{
		OverrideGrand gp = new OverrideGrand();
		parent p = new parent();
		child1 c1 = new child1();
		child2 c2 = new child2();
		gp.display();
		p.display();
		c1.display();
		c2.display();
		
		
		
		

	}

}
