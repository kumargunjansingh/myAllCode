package Programing_Class;
import java.util.*;
 
public class Check_No_Is_Even_Or_Odd_Using_Switch_Case {  
	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);  
		System.out.println("Enter the no.");
		int a = sc.nextInt();  
		
		int b = a%2;
	   
		switch(b)
		{
		case 0:
		{
			System.out.println("Even no");
			break;
		}
		
		default:
			System.out.println("Odd no");
			break;
		}
		
	}

}
