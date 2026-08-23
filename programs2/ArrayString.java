package programs2;
import java.util.Arrays;

public class ArrayString 
{

	public static void main(String[] args) 
	{
		int [] fileno = new int[4];//initialize the integer array
		fileno [0] = 45;
		fileno [1] = 40;
		fileno [2] = 18;
		fileno [3] = 39;
		
		String[] data = new String[4];//initialize the string array
		data[0]="Apple";
		data[1]="Banana";
		data[2]="Orange";
		data[3]="Cherry";
		System.out.println(Arrays.toString(fileno));//to print the contents of the fileno
		System.out.println(Arrays.toString(data));//to print the data array	

	}

}
