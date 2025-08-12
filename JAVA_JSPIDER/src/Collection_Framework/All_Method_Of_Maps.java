package Collection_Framework;

import java.util.HashMap;  

public class All_Method_Of_Maps {

	public static void main(String[] args)
	{
		
		HashMap<Integer,String> mp = new HashMap();
		mp.put(1, "Gunjan");  
		mp.put(2, "Anubhav");    
		mp.put(3, "Shivam"); 
		mp.put(4, "Piyush");  
		mp.put(5, "Ankit");        
		mp.put(6, "Shubham");    
		
		System.out.println("get() method");  
		
		System.out.println(mp.get(4));    
		
		System.out.println("remove() method");  
		
		mp.remove(6);
		   
		System.out.println(mp.get(6)); // it will return null  
		 
		System.out.println(mp.containsKey(5)); // it will return true-false     
		
		System.out.println(mp.containsValue("Ankit"));  // it will return true-false  
		
		System.out.println(mp.keySet());    
		
		System.out.println(mp.values());    
		
		System.out.println(mp.size());  
		
		System.out.println(mp.isEmpty());  

	}
	
}
