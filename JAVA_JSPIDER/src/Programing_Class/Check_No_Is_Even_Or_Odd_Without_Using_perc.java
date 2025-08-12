package Programing_Class;
import java.util.*;

public class Check_No_Is_Even_Or_Odd_Without_Using_perc {
public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter no");
	int a=sc.nextInt();
	
	if((a/2)*2==a)
	{
		System.out.println("Even No");
	}
	else
	{
		System.out.println("Odd no");
	}
}
}
