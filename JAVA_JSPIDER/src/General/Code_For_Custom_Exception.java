package General;

import java.util.Scanner;

class notEligibleForVote extends Exception       
{
	String str;
	notEligibleForVote()
	{
		System.out.println("You are not eligible for vote");
	}
	notEligibleForVote(String str)
	{
		this.str=str;
		System.out.println(str);
	}
}

public class Code_For_Custom_Exception {  
	
	public static void main(String[] args) throws notEligibleForVote                      
	{
		
		System.out.println("Enter User Age");
		Scanner sc = new Scanner(System.in);
		int age  = sc.nextInt();
		if(age<18)
		{
			
			throw new notEligibleForVote("App abhi balak hai vote ke liye abhi na soche");
			
		}
		
		else
		{
			System.out.println("Vote Succefully.....");
		}
		
	}
}
