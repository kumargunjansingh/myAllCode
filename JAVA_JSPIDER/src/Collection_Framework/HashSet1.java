package Collection_Framework;
import java.util.*;

public class HashSet1 { 
	public static void main(String[] args)
	{
		
		HashSet hs = new HashSet();  
		
		System.out.println("----------------------------------"); 
		
		boolean res = hs.isEmpty();
		int n = hs.size();  
		
		System.out.println("is set empty: "+ res);   
		System.out.println("Set Size: "+ n); 
		System.out.println("Set Element: "+ hs);    
		System.out.println("Adding Element");  
		
		hs.add(100);
		hs.add(2.5);
		hs.add("Jspider");
		hs.add('t');
		hs.add(true);
		hs.add(null); 
		
		res = hs.isEmpty();
		n = hs.size();  
		
		System.out.println("---------------------------------------");
		System.out.println("is set empty: "+ res);   
		System.out.println("Set Size: "+ n); 
		System.out.println("Set Element: "+ hs);  
		
		System.out.println("--------------------------------------------");  
		System.out.println("Adding Duplicate Element");  
		hs.add(100);    
		n=hs.size();      
		System.out.println("Set Size: "+n);
			
		
	}

}
