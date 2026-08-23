package module1programs;
import java.util.Arrays;

public class ArrayCopy
{

	public static void main(String[] args) 
	{
		int[] input = new int[4];//integer array named input of size 4
		input[0] = 66;
		input[1] = 44;
		input[2] = 88;
		input[3] = 22;
		int[] output = new int[input.length];//integer array named output declared with same length is 4.
		//default values for integer which ouput now array is[0,0,0,0]
		
		for(int i = 0; i<output.length;i++)//i=0;i<4.loop,output[i] is assigned value of input[i]
		{
			output[i] = input[i];//i=0 output is 0 and input [0] means [66,0,0,0] like this all will print
			output[1] = input[1];
			output[2] = input[2];
			output[3] = input[3];
		}
			
			System.out.println("your input array is:");
			System.out.println(Arrays.toString(input));
			System.out.println("your output array is:");
			System.out.println(Arrays.toString(output));
			
		}
			

	}


