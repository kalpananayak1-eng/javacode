package programs3;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHumanInput2 {

	public static void main(String[] args)
	{
		try
		{
			Scanner s1 = new Scanner(System.in);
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
			try
			{
				System.out.println("since we r doing addition make sure both values r int only");
				Scanner s1 = new Scanner(System.in);
				System.out.println("plz enter the value of a");
				int a = s1.nextInt();
				System.out.println("plz enter the value of b");
				int b = s1.nextInt();
				int sum = a+b;
				System.out.println("sum of the 2 no");
				System.out.println(sum);
			}
			catch(InputMismatchException i2)//here we declared 2 times try and catch block
			{
			
			}
		}
	}
}

			

				
			


