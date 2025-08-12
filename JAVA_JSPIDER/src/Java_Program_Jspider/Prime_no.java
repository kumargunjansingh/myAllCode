package Java_Program_Jspider;
import java.util.*;

import javax.lang.model.SourceVersion;

public class Prime_no {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int count = 0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
			    count++;
			}
		
	
		}
		
		if(count<=2)
		{
			System.out.println("no is prime no");  
		}
		else
		{
			System.out.println("Not a prime no");
		}
		
		
		
	}

}
