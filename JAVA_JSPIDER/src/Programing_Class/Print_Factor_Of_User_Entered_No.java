package Programing_Class;
import java.util.*;

public class Print_Factor_Of_User_Entered_No {
public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);  
	System.out.println("Enter the no."); 
	int a = sc.nextInt();  
	int sum=0;
	
//	for(int i=1;i<=a;i++)
//	{
//		if(a%i==0)
//		{
//			System.out.println(i);
//		}
//	} 
	
	for(int i=1;i<=a/2;i++)
	{
		if(a%i==0)  
		{
			System.out.println(i);
			sum=sum+i;      
		}
	}
	System.out.println(a);
	  
 System.out.println("Sum of all factor");  
 System.out.println(sum+a);
 
 
	
}
}
