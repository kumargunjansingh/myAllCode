package ArrayList;
import java.util.*;  

public class ArrayList6_Exp {

	public static void main(String[] args)
	{
		
		System.out.println("----------------");  
		
		ArrayList mixList = new ArrayList();
		
		mixList.add("text");
		mixList.add(100);
		mixList.add("demo");
		mixList.add(true);
		mixList.add('t');  
				
	    System.out.println("list all element");  
	    
	    for(int i=0;i<mixList.size();i++)
	    {
	    	System.out.println(mixList.get(i));
	    }
		
		
		
		
	}
}
