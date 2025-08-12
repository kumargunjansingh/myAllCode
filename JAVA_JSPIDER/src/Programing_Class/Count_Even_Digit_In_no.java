package Programing_Class;
import java.util.*;

public class Count_Even_Digit_In_no {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no");
		int num=sc.nextInt();
		int count=0;
		
		while(num>0)	  
		{
			int temp=num%10;
			if(temp%2==0)
			{
				count++;
			}
			num=num/10;
		}
		System.out.println(count);
	}


}
