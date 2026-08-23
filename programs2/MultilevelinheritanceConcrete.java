package programs2;

public class MultilevelinheritanceConcrete 
{
	static class ConcreteClass {
		void method1()
			{
				System.out.println("concrete class method1");
			}
		void method2()
		{
			System.out.println("concrete class method 2");
		}
			
		
static abstract class AbstractClass extends ConcreteClass {
	void  method3() {
		System.out.println(" AbstractClass method 3 (concrete)");
	}
	abstract void abstractmethod();
}
static class DerivedClass extends AbstractClass{
	@Override
	void abstractmethod() {
		System.out.println("DerivedClass implements abstractmethod ");
	}
}
	public static void main(String[] args)
	{
		DerivedClass ob = new DerivedClass();//an object of derived class
		ob.method1();//it is inherited from concrete class
		ob.method2();//it is also concrete class

		ob .method3();//it is inherited from abstractclass.
		ob.abstractmethod();//it is called and declared abstract in the AbstractClass but implemented in derivedclass.so it is overridden
	}
	
	}
}
	
				
		
