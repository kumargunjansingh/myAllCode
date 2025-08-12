package Programing_Class;
import java.util.*;

public class spy_no {
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter the no.");
		int num = sc.nextInt(); 
		int sum=0;
		int pro=1;
		
		while(num>0)
		{
			int temp = num%10;
	        sum=sum+temp;
			pro=pro*temp;
			num=num/10;
		}
//		System.out.println(sum);
//		System.out.println(pro);
		if(sum==pro)
		{
			System.out.println("No is spy no.");
		}
		else
		{
			System.out.println("No is not spy no.");
		}
	}

}
