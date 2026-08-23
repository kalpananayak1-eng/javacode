package programs3;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;

public class URLFileI
{

	public static void main(String[] args) throws MalformedURLException , FileNotFoundException
	{
		URL u1 = new URL("https://www.google.com"); 
		
		FileInputStream f1 = new FileInputStream("C:\\Users\\PC\\OneDrive\\Desktop");//COMPILE TIME ERROR
		
		

	}

}
