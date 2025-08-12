package Programing_Class;
import java.util.*;

public class Sum_Of_All_Odd_No_BTW1to50 {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter starting no.");
		int a = sc.nextInt();
		System.out.println("enter ending no.");
		int b = sc.nextInt();
		int sum=0;
		
		for(int i=a;i<=b;i++)
		{
			if(i%2!=0)
			{
				sum=sum+i;
			}
		}
		System.out.println("Sum of odd no btw a and b");
		System.out.println(sum);
		
	}

}
