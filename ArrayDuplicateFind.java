package module1programs;

public class ArrayDuplicateFind {

public static void main(String[] args)
	{
        int valueTocheck = 100;//initialization -integer variable valueTocheck  is initialized with the value 100
		
		int num[] = new int [6];//integer array num of size 6 is declared and initialized with values.
		num [0] = 40;
		num [1] = 60;
		num [2] = 50;
		num [3] = 100;//number is present index position 3
		num [4] = 150;
		num [5] = 100;//number is present index position 5
	   for(int i = 0; i<num.length;i++)//this loop iterates each element of the array num and index is start from 0 but not the length of array.
	       {
		if ( valueTocheck == num[i])//it compares the current array element num[i] with valueTocheck
		{
			System.out.println("yes the value is present in the array");
			System.out.println("The index position is ->"+i);
		}
	       }
	}
}
		
	       
	       

		
		
		
		
		

	


