package module1programs;
import java.util.Scanner;

public class PerimeterTriangleSc
{

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the length of the 3 sides of the triangle");
		
		System.out.println("side a");
		double a = sc.nextDouble();
		
		System.out.println("side b");
		double b = sc.nextDouble();
		
		System.out.println("side c");
		double c = sc.nextDouble();
		
		double perimeter = a+b+c;
		System.out.println("the perimeter of triangle is" + perimeter);
		
		sc.close();
		
		
		
		

	}

}
