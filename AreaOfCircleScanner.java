package module1programs;
import java.util.Scanner;

public class AreaOfCircleScanner 
{

	public static void main(String[] args)
	{
		Scanner s2= new Scanner(System.in);
		System.out.println("enter the circle radious");
		double r = s2.nextDouble();
		double circleresult = 2 * Math.PI * r;
		System.out.println("circle circumference:" + circleresult );
		System.out.println("\nenter 3 sides of triangle");
		double t1 = s2.nextDouble();
		double t2 = s2.nextDouble();
		double t3 = s2.nextDouble();
		double triangleresult = t1+t2+t3;
		System.out.println("Triangle:" + triangleresult);
		s2.close();
		
	  

	}

}
