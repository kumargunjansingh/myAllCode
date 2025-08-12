package Java_Program_Jspider;
import java.util.*;

public class Strong_no {  
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a no.");
		int n = sc.nextInt(); 
		int t2 = n;  
		int b=0;
		int sum = 0;
	
		while(n!=0)  
		{
			b=n%10;
			n=n/10;
			int fact = 1;  
			for(int i=1;i<=b;i++)    
			{
				fact=fact*i;	
			}
               sum = sum+fact;
		}
		
		
		
        n=t2;                                                                                           
//        System.out.println(n);
		if(sum==n)
		{
			System.out.println("No is Strong no");
		}
		else
		{
			System.out.println("No is not Strong no");  
		}  	
	}
	

}

