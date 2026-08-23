package programs2;

interface InterfaceA 
{
	void methodA();
}
interface InterfaceB extends InterfaceA
{
	void methodB();
}
interface InterfaceC extends InterfaceB 
{
	void methodC();
}
interface InterfaceD extends InterfaceC
{
	void methodD();
}
class MultiLevelInterfaceimple implements InterfaceD
{

	@Override
	public void methodA()
	{
		System.out.println("methodA implemented in classA");
	}
	@Override
	

public void methodB()
{
	System.out.println("methodB implemented in classB");
}
	@Override
	

public void methodC()
{
	System.out.println("methodC implemented in classC");
}
@Override
public void methodD()
{
	System.out.println("methodD implemented in classD");
}
	
	public static void main(String[] args) 
	{
		MultiLevelInterfaceimple ob = new MultiLevelInterfaceimple();
		ob.methodA();
		ob.methodB();
		ob.methodC();
		ob.methodD();
		
		
		
		
	}
	

	}


