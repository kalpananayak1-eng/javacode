package programs3;

public class ExceptionFORloop1
{

	public static void main(String[] args) throws InterruptedException// throws interruptedException
	{
		for (int i = 0 ; i<10; i++)
		{
			System.out.println(i);
			Thread.sleep(1000);//error will come just double click then it will be correct milisecond will come
		}
		

	}

}
