package programs2;

public class AbstractMethodOver
{
	abstract class Vehicle //abstract have no body.
	{
	abstract void start();//abstract method
	void stop()//concrete method.
	{
		System.out.println("vehicle is not going");
	}
	}
	
	
class Car extends Vehicle
{
    @Override
	void start()//here Override
	{
    	System.out.println("car started");
	}
}

	
	public static void main(String[] args)
	{
		AbstractMethodOver copy = new AbstractMethodOver(); //an abstract class cannot be instantiated  directly.so we r creating object of a concrete subclass
		Car c1 = copy. new Car();//instance of the car class created 
		c1.start(); //call executes the Overridden
		c1.stop(); 
		
	
	
	
		

	}

}
