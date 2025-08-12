package Revision_Collection;

import java.util.HashSet;
import java.util.Iterator;

public class HashSet1111 {
	public static void main(String[] args) {
		
		String[] str = {"Apple","Banana","Grapesh","Mango","Banana","Apple"};
		
		HashSet<String> hs1 = new HashSet<String>();
		HashSet<String> hs2 = new HashSet<String>();
		
		for(String st:str)
		{
			if(!hs1.add(st))
			{
				hs2.add(st);
			}  
		}
		
		Iterator itr = hs2.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		
	}

}
