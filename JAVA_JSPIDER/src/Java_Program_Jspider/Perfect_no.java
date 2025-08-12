package Java_Program_Jspider;  
import java.util.*;

public class Perfect_no {
 
	public static void main(String[] args) { 
		Scanner sc = new Scanner(System.in);  
		System.out.println("Enter a no.");  
		int n = sc.nextInt();  
		int sum = 0;  
		
		
		for(int i=1;i<=n;i++)  
		{                            
		  if(n%i==0 && i!=n)
		  {
           
			  System.out.println(i);
			  sum = sum + i;   
		  }       
	} 
		  System.out.println("Perfect no is");
		  System.out.println(sum);
}
}           