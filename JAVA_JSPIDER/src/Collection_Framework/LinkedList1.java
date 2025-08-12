package Collection_Framework;  
import java.util.*;  

public class LinkedList1 {
	public static void main(String[] args)  
	{
		
		LinkedList ll = new LinkedList();  
		
		
		ll.add(10); 
		ll.add("Gunjan");  
		ll.add(15);  
		ll.add(20);  
		ll.add("Anubhav");  
		ll.add(20);  
		ll.add(20);  
		
//		System.out.println(ll);  
		
		Iterator itr = ll.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());           
		}
		
		System.out.println(ll.get(1));
		System.out.println(ll.contains(10));
		System.out.println(ll.lastIndexOf(20));
		System.out.println(ll.subList(1, 4));
        System.out.println(ll.set(1, "Anubhav"));
		
        
		System.out.println(ll);  
		
		
		ArrayList al = new ArrayList();   
//		ll.add("Ram"); 
//		ll.add("jan");  
//		ll.add(55);  
//		ll.add(220);  
//		ll.add("subhav");  
//		ll.add(210);  
//		ll.add(420); 	  
		
		System.out.println("--------------addAll------------------------");
		
		
		System.out.println(al.addAll(ll));  
		
		System.out.println(al);
		
		
		
        
	}

}
