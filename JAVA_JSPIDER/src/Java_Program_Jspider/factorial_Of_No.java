package Java_Program_Jspider;
import java.util.*;

import javax.sound.midi.Soundbank;  
public class factorial_Of_No {
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();  
		int fact = 1;
		for(int i=n;i>1;i--)  
		{                   
			fact = fact*i;  
			
		}
		System.out.println(fact);
	}

}                 