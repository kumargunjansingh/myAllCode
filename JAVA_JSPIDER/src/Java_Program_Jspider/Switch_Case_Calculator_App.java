package Java_Program_Jspider;
import java.util.*;
import java.util.Scanner;

import javax.sound.midi.Soundbank;

public class Switch_Case_Calculator_App { 
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of a");
		int a = sc.nextInt();  
		System.out.println("Enter the value of b");
		int b = sc.nextInt();
		int result;
		System.out.println("Enter the Operator");  
		char ch = sc.next().charAt(0);
		switch(ch)
		{
		case '+':    
			result = a+b;             
			 System.out.println(result);  
			break;
		case '-':
			result = a-b;
			System.out.println(result);
			break;
		case '*':           
			result = a*b;
			System.out.println(result);
			break;
		case '/':
			result = a/b;
			System.out.println(result);
			break;
			default:
				System.out.println("Invalid Operator");
				
		                               
		}	
	}

}
