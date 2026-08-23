package programs2;

public interface InterfaceBird 
{
	void sound();
	void sleep();
}
class Bird1 implements InterfaceBird // calls its sound() and sleep() methods
{
	
public void sound()
	
	{
		System.out.println("bird says chin chin");
	}
	
public void sleep()
	
	{
		System.out.println("sleeping bird");
	}


public static void main(String[] args)
	{
		Bird1 b = new Bird1();
		b.sound();//call executes
		b.sleep();
		

	}

}
