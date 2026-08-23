package module1programs;
import java.util.Arrays;

public class ArrayAverage 
{
	public static void main(String[] args)
	{
		double [] array1 = new double[4];//it initializes double array array1 with 4 values and sum variable is  0
		array1[0]=20;//double means (20.0,40.0,55.0,80.0)
		array1[1]=40;
		array1[2]=55;
		array1[3]=80;
		double sum = 0;//sum = 0.0 
		for(int i = 0; i<=array1.length-1;i++)//this loop iterates the array from index 0 to array1.length-1
		{
			sum = sum + array1[i];//it adds each element of the array to the sum
		}
		System.out.println(sum);
		double average = sum/array1.length;//it calculate the average by dividing the sum by the arrays length
		System.out.println("the average of all the values in the given array is->" +average);	

	}

}
