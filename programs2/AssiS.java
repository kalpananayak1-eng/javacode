package programs2;
class t3
{
	t3(int a,int b)
	{
		System.out.println("Supermost");
	}
}
class t2 extends t3
{
	t2(double c)
	{
		super(30,40);
		System.out.println("Super");
	}
}

public class AssiS extends t2
{	

	 AssiS(String a, char b)
	{
		super(4.6);
		System.out.println("Sub ");
		
	}

	public static void main(String[] args)
	{
		new AssiS("char",'x');
		

	}

}
