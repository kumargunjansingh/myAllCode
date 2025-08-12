package Java_Program_Jspider;
import java.util.*;

public class Reverse_Of_Number {
	public static void main(String[] args)
	{
	  Scanner sc = new Scanner(System.in);  
	  System.out.println("Enter the no");
	  int n = sc.nextInt();
	  int b;
		              
//	  To the help of while loop                       

	  while(n!=0)
	  {
		  b = n%10;
		  n= n/10;
		  System.out.print(b);
		
	  }
	}

}
