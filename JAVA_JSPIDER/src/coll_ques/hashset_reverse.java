package coll_ques;
import java.util.*;  ;

public class hashset_reverse {  
	
	public static void main(String[] args)  
	{
		
		
		HashSet hs = new HashSet(); 
	 
		hs.add(27);  
	    hs.add(15);  
		hs.add(2);
		hs.add("Anubhav"); 
		hs.add("Ram");  
		hs.add(3);
		hs.add("Gunjan");  
	      
		
		System.out.println();
		System.out.println();
		
		System.out.println("HashSet reverse");
		System.out.println("--------------------------");
		
		List al = new ArrayList(hs);                             
		
		System.out.println(al);
		
		Collections.reverse(al);
		
		System.out.println(al);
		
		
	}

}
