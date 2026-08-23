package programs3;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHumanInput
{

	public static void main(String[] args) 
	{
		try
		{
			Scanner s1 = new Scanner(System.in);//calling parameterised constructor
			System.out.println("plz enter the value of a");
			int a = s1.nextInt();
			System.out.println("plz enter the value of b");
			int b = s1.nextInt();
			int sum = a+b;
			System.out.println("sum of the 2 no");
			System.out.println(sum);
			s1.close();
		}
		catch(InputMismatchException i1)
		{
			System.out.println("handled the exception");//output i entered 4 and 5 it came 9.but i entered a and b i got handled exception

		}
			
		}
}


			
			
			
		

	


