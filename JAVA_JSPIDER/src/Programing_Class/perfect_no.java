package Programing_Class;
import java.util.*;


public class perfect_no {
	
	static void perfectno(int a)
	{
		int sum=0;
		for(int i=1;i<=a/2;i++)
		{
			if(a%i==0)
			{
				sum=sum+i;
//				System.out.println(i);
			}
		}
		
//		System.out.println(sum);
		
		if(a==sum)
		{
			System.out.println("No is perfect no..");
		}
		else
		{
			System.out.println("No is not perfect no..");
		}
		
	}
	
	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a no.");
		int a = sc.nextInt();
		perfectno(a);  
		
		
	}

}
