package Java_Program_Jspider;  
import java.util.*;

public class Count_Of_digit {  
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int count = 0;  
		int b = 0;
		while(n!=0)
		{
			b = n%10;
			n = n/10;
			count++;
		}
		System.out.println(count);
		
				
	
	   
	}

}




