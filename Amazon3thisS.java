package module1programs;
class Car
{
	Car(char p)
	{
		
	System.out.println("5th cons");
}
	Car()
	{
		//this('g');
		System.out.println("6th cons");
	}
}

public class Amazon3thisS extends Car
{

	 Amazon3thisS(int a)
	{
		 super();
		 System.out.println("4th cons");	
	}
	 Amazon3thisS()
		{
		 this(56);
		 
			 System.out.println("3rd cons");	
		}

			
	public static void main(String[] args)
	{
		new Amazon3thisS();
	}
	

	}


