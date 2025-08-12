package final_java_Mock;

import java.util.Iterator;
import java.util.LinkedList;

public class linked_list_using_generic {
	public static void main(String[] args) {
		
		LinkedList<Integer> l1 = new LinkedList();
		l1.add(5);
		l1.add(15);
		l1.add(98);
		l1.add(20);
		
		Iterator i1 = l1.iterator();  
		
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		
		
	}

}
