package Programing_Class;
import java.util.*;

public class How_Many_Digit_In_Number {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.");
		int a = sc.nextInt();  
		int count = 0;
		
		
		while(a>0)
		{
			a = a/10;
			count++;
		}
		System.out.println(count);
	}

}
