package Java_Program_Jspider;
import java.util.*;

public class Product_of_no_While_Loop {
public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a no");
	int n = sc.nextInt();  
	int b;
	int pro = 1;
	while(n!=0)
	{  
		b = n%10;
		n = n/10;  
		pro = pro*b;
		
	}        
	System.out.println(pro);
	  
	
	
}
}
