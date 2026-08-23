package module1programs;

abstract class SchoolAb 
{
	abstract void student();
	static void playschool()
	{
		System.out.println("concrete method");
	}
}
class Play extends SchoolAb//concrete class //inherited from SchoolAb and provide implementation
{
	void student()
	{
		System.out.println("implementation for the abstract method");
	}


	public static void main(String[] args) 
	{
		Play p1 = new Play();//object of the concrete class
		
		p1.student();//calls implement abstract method
		p1.playschool();//calls the inherited concrete method
		//we can not create an object of the abstract class SchoolAb directly.it will cause compilation error
		
	}

}
