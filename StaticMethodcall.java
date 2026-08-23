package module1programs;

public class StaticMethodcall
{
public	static void add()
	{
		int a=10;
		int b=30;
		int sum=a+b;
		System.out.println(sum);
	}
public	static void sub()
	{
		
		int a=40;
		int b=30;
		int c=a-b;
		System.out.println(c);
	}
public	static void  mul()
{
	
	int a=40;
	int b=30;
	int c=a*b;
	System.out.println(c);
}
		
	public static void main(String[] args)
	{
		System.out.println("result of add");
		add();
		System.out.println("the result of sub");
		sub();
		

	}

}
