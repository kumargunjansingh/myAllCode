package Programing_Class;
import java.util.*;

public class Strong_No {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.");
		int no=sc.nextInt();  
		int d;
		int fact=1;
		int sum=0;
		int num2=no;
		
		 while(no>0)
		 {
			 d=no%10;  
			 for(int i=1;i<=d;i++)
			 {
				fact=fact*i; 
			 }
			no=no/10;
			sum=sum+fact;
			fact = 1;
			
		 }
	
     if(num2==sum)
     {
    	 System.out.println("Strong no.");
     }
     else
     {
    	 System.out.println("Not a strong no");
     }
	}

}
