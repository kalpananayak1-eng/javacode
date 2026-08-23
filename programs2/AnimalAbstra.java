package programs2;

abstract class  AnimalAbstra //abstract class//cannot be instance
{
	
	  abstract void makesound(); //abstract method must be  implement by any concrete class
	  void sleep() {  //it also has a concrete method
		
		
			System.out.println("hoooo");
	 }
}
			
interface Van {  //it defines a contract for classes that implement it
	void start();  //it must be implement by implementing class
}
class Tiger extends AnimalAbstra implements Van{  //this class is a concrete implementation
	  @Override
	  void makesound() {
	
		System.out.println("aaaa");
	}
	  
	  public void start() {
	  
	
		System.out.println("vehicle start sound");
	}

	
	public static void main(String[] args)
	{
		Tiger t = new Tiger(); //instance of the tiger class and calls its methods
		t.makesound();
		t.start();
		t.sleep();
		

	}

}
