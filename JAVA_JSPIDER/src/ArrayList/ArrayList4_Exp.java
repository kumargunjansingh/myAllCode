package ArrayList;  
import java.util.*;  

public class ArrayList4_Exp {  
	public static void main(String[] args)  
	{
		System.out.println("main method started");  
		ArrayList numlist = new ArrayList();
		numlist.add(100);  
		numlist.add(500);  
		numlist.add(400);  
		numlist.add(200);    
		
	System.out.println("for loop");

	
	
		System.out.println("Is List Empty? "+numlist.isEmpty());  
		
		System.out.println("list element are");
		System.out.println(numlist);  
		
		System.out.println("replacing element");   
		numlist.set(2, 700);  
		System.out.println("list element are");  
	    System.out.println(numlist);  
	    
	    System.out.println("clearing all the element");  
	    numlist.clear();  
	    
	    System.out.println("list array element");  
	    
	    System.out.println(numlist);
		
	    System.out.println("Is list empty? "+numlist.isEmpty()); 
	   
	    
	    System.out.println("main method ended");
	    
	    
	}

}
