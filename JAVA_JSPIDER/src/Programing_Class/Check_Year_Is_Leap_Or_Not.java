package Programing_Class;
import java.util.*;  

public class Check_Year_Is_Leap_Or_Not {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Year");
		int y=sc.nextInt();   
		int result;
		
		if((y%4==0&&y%100!=0)||y%400==0)
		{
			result = 1;
		}
		else
		{
			result =0;
		}
		
		switch(result)
		{
		case 1:
			System.out.println(y+": "+"Year is leap year");
			break;
		case 0:
			System.out.println(y+": "+"Year is non leap year");
			break;
			
		}
		
	}

}
