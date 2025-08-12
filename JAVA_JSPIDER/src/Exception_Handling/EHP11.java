package Exception_Handling;
import java.util.*;

public class EHP11 { 
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);   
		try {
			System.out.println("Try-Block");  
			System.out.println(100/0);  
		}  
		catch(ArithmeticException e)  
		{
			System.out.println("Catch-Block");
		}  
		finally {
			sc.close();
			System.out.println("Finally-Block");
		}
	}  

}
