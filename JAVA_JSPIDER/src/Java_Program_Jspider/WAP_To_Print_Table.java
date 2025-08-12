package Java_Program_Jspider;
import java.util.*;

public class WAP_To_Print_Table { 
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("write a no");
		int n = sc.nextInt();
		int tab = 1;  
		for(int i=1;i<=10;i++)
		{
			tab = i*n;
			System.out.println(n+"*"+i+"="+tab);
		}
		
		
	}

}
