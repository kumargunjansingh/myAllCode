package ArrayList;
import java.util.*;  

public class ArrayList5_Exp { 
	public static void main(String[] args)
	{
		System.out.println("----------------------");  
		
		ArrayList strList = new ArrayList(); 
		strList.add("Gunjan");
		strList.add("krishna");
		strList.add("Harsh"); 
		
		System.out.println("List Element");
		System.out.println(strList);
		
		String element = (String)strList.get(2);
		System.out.println(element.toUpperCase());
		System.out.println(element);  
		
	}

}
