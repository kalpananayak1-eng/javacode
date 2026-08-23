package programs2;

public interface InterfaceExtend //First interface
{
	void methodA();
}
interface InterfaceB2 //second interface
{
	void methodB();
}
class Relation implements InterfaceExtend, InterfaceB2//class implementing both interfaces
{
	@Override
	public void methodA()
	{
		System.out.println("implementation of methodA in Relation");
	}
	@Override
	public void methodB()
	{
		System.out.println("implementation of methodB");
	}

	

	public static void main(String[] args)
	{
		Relation ob = new Relation();//creating an object of the relation class
		ob.methodA();//calling the method.
		ob.methodB();
			
	}

}
