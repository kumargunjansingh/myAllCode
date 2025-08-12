package Java_Program_Jspider;
import java.util.*;
public class Aimstrong_no {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int count = 0;  
		int t2 = n;
		int t3 = n;
		int sum = 0; 
		int p;
		int rem;
		int b= 0;
		int arms = 0;

//		System.out.println(t2);  
		while(n!=0)  
		{ 
			b=b%10;
			n= n/10;
			
			count++;    
		} 
//		System.out.println(count);
		
		n=t2;  
		while(n!=0)
		{
			 rem = n%10;     
			n = n/10;  
			p=1;
			for(int  i=1; i<=count; i++)  
			{  
				p=p*rem;   
			
		    } 
			sum = sum+p;
			System.out.print(p + " ");
		
		}
		System.out.println(sum); 
		
		System.out.println(n);

		n = t3;
		
		if(sum==n)
		{
			System.out.println("No is Armstrong");
		}
		else
		{
			System.out.println("No is not a Armstrong");
		}
		
	}

}
