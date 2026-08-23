package module1programs;
class ParentClass
{
	ParentClass()
	{
		System.out.println("parent class constructor call");
	}	
}

 class ChildCllass extends ParentClass 
{
	 ChildCllass()
		
		{
			//super() is implicitly called here
			System.out.println("ChildCllass constructor is call");
		}	

	public static void main(String[] args)
	{
		System.out.println("creating child class object");
		ChildCllass c1 = new ChildCllass();
	}

}
