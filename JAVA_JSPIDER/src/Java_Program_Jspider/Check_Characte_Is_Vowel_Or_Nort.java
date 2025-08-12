package Java_Program_Jspider;
import java.util.*;

import javax.sound.midi.Soundbank;

public class Check_Characte_Is_Vowel_Or_Nort {
	public static void main(String[] args)
	{   
		Scanner sc = new Scanner(System.in);    
		System.out.println("Enter char");
		char ch = sc.next().charAt(0);
		if((ch>='A'&&ch<='Z')||(ch>='a'&&ch<='z')) 
		{
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
			{
				System.out.println("Character is vowel");
			}
			else
			{
				System.out.println("Character is a consonat");
			}

		}
		else
		{
			System.out.println("Character is not alphabet");
		}
				
	}

}
