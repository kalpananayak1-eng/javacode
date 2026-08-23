package module1programs;
import java.util.Scanner;

public class SwitchScanner
{

	public static void main(String[] args)
	{
		Scanner s1 = new Scanner(System.in);
		System.out.println("entetr number (1 to 3)");
		int number = s1.nextInt();
		switch(number)
		{
		case 1:
			System.out.println("option 1: Hello");
			break;
		case 2:
			System.out.println("option 2:welcome");
			break;
		case 3:
			System.out.println("option 3:Good Luck");
			break;
		default:
			System.out.println("invalid choice.plz enter 1,2 or 3");
		s1.close();	
		}

	}

}
