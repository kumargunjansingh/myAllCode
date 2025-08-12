package Collection_Framework;
import java.util.*;  


public class ArrayList1 {
	
	public static void main(String[] args)
	{
		
		
		ArrayList ar1 = new ArrayList();  
		
		
		ar1.add(12);  
		ar1.add("Singh"); 
		ar1.add(15);  
		ar1.add("Singh"); 
		ar1.add("Singh"); 
		ar1.add("Singh");
		ar1.add(null);
		ar1.add(null);          
		
		System.out.println(ar1);  
		
		 
		Iterator itr = ar1.iterator();            
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
	
		
		ListIterator itr1 = ar1.listIterator(); 
		
		itr1.next();
		itr1.next();
		itr1.next();
		itr1.next();
		itr1.next();
		itr1.next();
		itr1.next();
		itr1.next();
		
		
		System.out.println("----------------------------------------------------------------");
		
		while(itr1.hasPrevious())
		{
			System.out.println(itr1.previous());
		}  
		
		
//		System.out.println("-------------------------------------------------------------------");
//		
//		System.out.println("Removing null element in with remove method in iterator");
//		while(itr.hasNext())
//		{
//			Object element = itr.next();    
//			
//			if(element==null)
//			{
//				itr.remove();
//			 
//			}		
//			
//		}
//		
//		System.out.println(ar1);

//		System.out.println("-----------------------------------------------------");  
//		
//		System.out.println("Replace collection element using set");  
//		
//		while(itr1.hasNext())
//		{
//			Object element = itr1.next();
//			
//			if(element == null)
//			{
//				itr1.set("Cutiiee");
//			}
//			
//			
//		}
//		
//		System.out.println(ar1);    
		
		
//		System.out.println("---------------------------------------");
//		
//		
//		System.out.println("Adding element");  
//		
//		
//		while(itr1.hasNext())
//		{
//			 Object element = itr1.next();
//			if ("Singh".equals(element)) {
//                itr1.add("AddedAfterSingh"); // Add after "Singh"
//            }
//		}
//		
//		System.out.println(ar1);            
		
		
	}

}
