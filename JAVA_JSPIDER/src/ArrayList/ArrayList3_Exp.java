package ArrayList;
import java.util.*;  
import java.util.ArrayList;

public class ArrayList3_Exp {  
	public static void main(String[] args)
	{ 
		
		System.out.println("main method started");  
		ArrayList numlist = new ArrayList();
		numlist.add(100);
		numlist.add(300);
		numlist.add(500);
		numlist.add(400);  
		
//		accesing element @ index 2 
		System.out.println(numlist.get(2));  
		
		System.out.println("accesing all the element and printing it based on index");  
		
		for(int index=0;index<numlist.size();index++)
		{
			System.out.println(numlist.get(index));
		}
		
		
		
		
	}

}
