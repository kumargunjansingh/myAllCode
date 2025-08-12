package Programing_Class;
import java.util.*;

public class Sum_Of_Each_Digit_Present_In_User_Entered_No {
	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.");
		int num = sc.nextInt();
		int sum = 0;
		
		
		while(num>0)
		{
			int temp=num%10;
			sum=sum+temp;
			num=num/10;
		}
		System.out.println("Sum of each digit no.");
		System.out.println(sum);
		
		
	}

}
