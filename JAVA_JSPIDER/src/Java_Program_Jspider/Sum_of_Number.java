package Java_Program_Jspider;

import java.util.Scanner;

import javax.sound.midi.Soundbank;

public class Sum_of_Number {

	public static void main(String[] args) {  
	
		  Scanner sc = new Scanner(System.in);  
		  System.out.println("Enter the no");
		  int n = sc.nextInt();
		  int b;
		  int sum = 0;
		 
		  while(n!=0)
		  {
			  b = n%10;
			  n = n/10;
			  sum = sum+b; 
			  
		  }
		  System.out.println(sum);
	}

}
