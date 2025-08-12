package Regular_Expression;
import java.util.*;
import java.util.regex.Pattern;  

public class Reg_Exp2 {
public static void main(String[] main)  
{
	Scanner sc = new Scanner(System.in);  
	String s1 = sc.next();
	String s2 = sc.next();  
	
	if(Pattern.matches("[0-9]*", s1) && Pattern.matches("[0-9]*", s2))
	{	
		int n1 = Integer.parseInt(s1); 
		int n2 = Integer.parseInt(s2);  
		System.out.println(n1+n2);  
	}  
	else
	{
		System.out.println("Invalid....");
	}  
	
}
}
