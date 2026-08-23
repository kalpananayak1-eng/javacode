package programs2;

public class MultiInheriM1
{
	void sanjay()
	{
		System.out.println("Doing job");
	}
}
class MultiInheriM2 extends MultiInheriM1
{
	void siddhi()
	{
		System.out.println("Going to 8th class");
	}
}
class MultiInheriM3 extends MultiInheriM2
{
	void shanvi()
	{
		System.out.println("Going to 2nd class");
	}

	public static void main(String[] args) 
	{
		System.out.println("Sweet Family");
		
		MultiInheriM3 s1 = new MultiInheriM3();
		s1.shanvi();
		s1.siddhi();
		s1.sanjay();
		

	}

}
