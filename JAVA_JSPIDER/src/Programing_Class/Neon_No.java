package Programing_Class;
import java.util.*;  

public class Neon_No {  
	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);  
		System.out.println("Enter the no.");
		int num = sc.nextInt();
		int sum=0;
		
		int neon=num*num;
//		System.out.println(neon);
		
		while(neon>0)
		{
			int temp=neon%10;
			sum=sum+temp;
			neon=neon/10;  
		}
//		System.out.println(sum);
		if(sum==num)
		{
			System.out.println("No is neon no.");
		}
		else
		{
			System.out.println("No is not a neon no.");
		}
		
		
	}

}
