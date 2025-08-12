package Java_Mock2;
import java.util.*;

public class Store_Duplicate_Object_In_TreeSet {
	public static void main(String[] args)
	{
		TreeSet ts = new TreeSet(new mycomparator());
		ts.add(20);
		ts.add(200);
		ts.add(120);
		ts.add(220);
		ts.add(20);
		
		Iterator itr = ts.iterator();  
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		ArrayList al = new ArrayList();
		al.add(20);
		al.add(120);
		al.add(220);
		al.add(70);
		al.add(90);
		al.add(80);
		
//		ListIterator litr = al.listIterator();
//		litr.next();
//		litr.next();
//		litr.next();
//		litr.next();
//		litr.next();
//		litr.next();
//		
//		
//		while(litr.hasPrevious())
//		{
//			System.out.println(litr.previous());
//		}    
		
	}

}
