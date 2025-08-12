package Programing_Class;
import java.util.*;

import java.util.Scanner;

public class Product_Of_Each_Digit_No {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.");
		int num = sc.nextInt();
		int pro=1;
		
		while(num>0)
		{
			int temp = num%10;
		    pro=pro*temp;
		    num=num/10;
		}
		System.out.println(pro);
	}

}
