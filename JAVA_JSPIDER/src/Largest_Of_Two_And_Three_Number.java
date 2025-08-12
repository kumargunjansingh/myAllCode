import java.util.Scanner;
import java.util.*;

public class Largest_Of_Two_And_Three_Number {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		//System.out.println("Enter the value of a");
		int a = sc.nextInt();
		//System.out.println("Enter the value of b");
		int b = sc.nextInt();
		//System.out.println("Enter the value of c");
		int c = sc.nextInt();
		
//		Program for largest of two numbers
//		if(a>=b)
//		{
//			System.out.println("a is Largest number");
//		}
//		else
//		{
//			System.out.println("b is largest number");
//		} 
		
		
		if(a>=b && a>=c)
		{
			System.out.println("a is largest number");
		}
		else if(b>=a && b>=c)
			{
				System.out.println("b is a largest number");
			}
		else if(c>=a && c>=b)
			{
				System.out.println("c is largest number");
			}
		
		
	}
}
