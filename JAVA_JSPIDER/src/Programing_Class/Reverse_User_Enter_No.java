package Programing_Class;
import java.util.*;

public class Reverse_User_Enter_No {
public static void main(String[] args)
{
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the no.");
	int num = sc.nextInt(); 
	int rev=0;
	

	while(num>0)
	{
		rev=rev*10+num%10;
		
		num=num/10;  
		
	}
	System.out.println(rev);
	

}
}
