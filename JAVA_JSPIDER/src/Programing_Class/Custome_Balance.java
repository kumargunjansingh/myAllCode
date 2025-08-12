package Programing_Class;
import java.util.*;

public class Custome_Balance {
	public static void main(String[] args)
	{
		int bal=20000;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Withdraw Amount");  
		int a = sc.nextInt();  
		
		
		if(bal>=a)
		{
			System.out.println("Withdraw Successful");
			int d=bal-a;
			System.out.println("remaing amount" +d);
		}
		else
		{
			System.out.println("Withdraw Failed insufficient balance");
		}
	}

}
