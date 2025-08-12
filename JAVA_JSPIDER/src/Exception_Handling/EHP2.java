package Exception_Handling;
import java.util.*; 

public class EHP2 {  
	public static void main(String[] args) 
	{
		System.out.println("Start"); 
	 
	try {
		Scanner sc = new Scanner(System.in);  
		System.out.println("Enter numerator"); 
		int x = sc.nextInt();  
		System.out.println("Enter Denominator");  
		int y = sc.nextInt();
		int div = x/y;
		System.out.println(div);
	}  
	catch(ArithmeticException a)
	{
		System.out.println("Denominator should not be zero");
	} 
	System.out.println("End");

}
}
