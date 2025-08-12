package Programing_Class;

import java.util.*;

public class No_Is_even_or_Odd {
public static void main(String[] args )
{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter no");
	int a=sc.nextInt();
	if(a%2==0)
	{
		System.out.println("even no");
	}
	else
	{
		System.out.println("Odd no");
	}
}
}
