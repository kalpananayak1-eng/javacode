package programs2;

public class Herierical
{
	void train()
	{
		System.out.println("Train is at Hyderabad");
	}
}
class Tree extends Herierical
{
	void bus()
	{
		System.out.println("bus is at Pune");
	}
}
class Grass extends Herierical
{
	void car()
	{
		System.out.println("car is at lingampally");
	}
	
	public static void main(String[] args)
	{
		Grass g = new Grass();
		g.car();
		g.train();
		Tree t1 = new Tree();
		t1.bus();
		t1.train();
		
		

	}

}
