package programs2;

public class AbstractConcrete
{
	abstract class Vehicle
	{
		abstract void start();
		abstract void stop();
	}
		
	class Car extends Vehicle
	{
		void start()
		{
			System.out.println("car started");
		}
		void stop()
		{
			System.out.println("car stopped");
			
		}
	}

	public static void main(String[] args)
	{
		AbstractConcrete ac = new AbstractConcrete();
		Car c1 = ac.new Car();
		c1.stop();
		c1.start();
		
	}
		

	}


