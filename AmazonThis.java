package module1programs;

public class AmazonThis 
{

	public AmazonThis()
	{
		//this(40);
		System.out.println(" Ist cons call");
		
	}
	AmazonThis(int a)
	{
		this();
		System.out.println("2nd cons call");
	}

	public static void main(String[] args)
	{
		new AmazonThis(40);
		

	}

}
