package Programing_Class;
import java.util.*;

public class Palindrome_No {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.");  
		int n = sc.nextInt();  
		
		int temp=0; 
		int rev=n;
	  
		while(n>0)
		{
			temp=temp*10+n%10;
			n=n/10;
		}
		 
//		System.out.println(temp);
		
		if(rev==temp)
		{
			System.out.println("No. is palindrome");
		}
		else
		{
			System.out.println("Not a palindrome");
		}
		
	}
}
