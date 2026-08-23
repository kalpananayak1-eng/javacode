package programs2;
import java.util.Scanner;
import java.lang.Math;

public class AbstractAreaOfCircle 
{
	abstract class Shape
	{
		abstract void calculatearea(double radius);//abstract method
	}
	
	class Circle extends Shape{   //concrete class circle //calculate area method  is overrides
		@Override
		void calculatearea(double radius) {
			double area = Math.PI * radius * radius;
			System.out.println("area of circle is:"  + area);
		}
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in); //create a scanner object .it is user input for the circles radius
		System.out.println("enter the radious of the circle");
		double radious = sc.nextDouble();
		
		AbstractAreaOfCircle ab = new AbstractAreaOfCircle(); //it instantiates this class then create a circle object.
		Shape s1 = ab.new Circle();
		s1.calculatearea(radious);//it calls the method
		sc.close();
		
	}
}


	


		
