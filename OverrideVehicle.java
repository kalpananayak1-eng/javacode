package module1programs;

public class OverrideVehicle
{
	void car()
	{
		System.out.println(" super class with method name car ");
	}
}
class vehicle2 extends OverrideVehicle
{
	void car()
	{
		super.car();//explicitly call car method of its immediate parent class;
		System.out.println("sub class with method name car");
		
	}



	public static void main(String[] args)
{
		vehicle2 v2 = new vehicle2();
		v2.car();


	}

}
