package programs3;

public class PrimitiveTypecasting1
{

	public static void main(String[] args)
	{
		//1st : int to double
		int i = 120;     //implicit widening
		double d = i;
		System.out.println("implicit number is:"  + d);
		
		double d1 = (double)i;  ///explicit widening
		System.out.println("explicit number is:"  + d1);
		
		 //double to int
		
		double d2 = 400.20; //implicit narrowing
		int i2 = (int)d2;
		System.out.println("implicit double to int:" + i2);
		int i3 = (int)d2;
		System.out.println(" double to int explicit number is:"  + i3);
		//int into long
		int i4 =600;
		Long l2 = (long)i4;//implicit widening
		System.out.println("implicit int into long:" + l2);
		Long l3 = (long)i4;
		System.out.println("explicit int into long:" + l3);
		
		//float into double widening
		float f = 2.345f;
		double d4 = (double)f;
		System.out.println("implicit  float into double is: " + d4);
		
		double d5 = (double)f;
		System.out.println("explicit float into double is:" + d5);
		

		
	}

	     
	

}
