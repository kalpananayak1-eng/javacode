package programs2;

public class Vehicle 
{
	
	void drive()
	{
		System.out.println("Long Drive");
	}
}
class Car extends Vehicle
{
	void drive(String name)
	{
		System.out.println("Adventure Rhythm");
	}
}
class Punch extends Car
{
	void drive(int speed)
	{
	System.out.println("60 speed");
}

void drive(int speed,String name )
{
}
	
	public static void main(String[] args)
	{
		Punch p1 = new Punch();
		//Car p1 = new Car();
		
		p1.drive();
		p1.drive("name");
		p1.drive(90);
		
		

	}





}




