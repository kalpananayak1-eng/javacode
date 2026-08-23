package programs2;
import java.util.Arrays;//use the scanner class for input
import java.util.Scanner;//for input

public class ArrayInput
{
	public static void main(String[] args)
	{
		int n;//variable n is declared to store the size of array.
		Scanner sc = new Scanner(System.in);//scanner object named is sc is created to read input from (system.in)
		
		System.out.println("Enter the size of array you want to store");
		n = sc.nextInt();//it is stored the variable n.
		int[] fileno = new int[n];//integer array named fileno is declared and initialized with the size by user n.
		
		for (int i = 0;i<fileno.length;i++)
		{
			System.out.println("Enter the value of array at the index position -> " + (i + 1));
			fileno[i] = sc.nextInt();//input value is read using sc.ne......assigned to current array fileno[i].
		}
			System.out.println(" the final array is :");
			System.out.println(Arrays.toString(fileno));//this method is used to convert the entire array in a readable string format
			sc.close();
			
		}
		
		

	}


