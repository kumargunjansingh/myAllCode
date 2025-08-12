package Collection_Framework;

import java.util.ArrayList;
import java.util.ListIterator; 

public class listIterator {
	

	       public static void main(String[] args) {
	    	   
	    	   System.out.println("Started");
	    	   
	    	   ArrayList<String> fruitlist = new ArrayList<String>();
	    	   
	    	   fruitlist.add("Apple");
	   		   fruitlist.add("Grapes");
	   		   fruitlist.add("mango");
	   		   fruitlist.add("orange");
	   		   fruitlist.add("Kiwi");
	   		   
	   		ListIterator<String> itr = fruitlist.listIterator();
	   		   System.out.println("List item in forward direction");
	   		   while(itr.hasNext()) {  
	   			   String fruit= itr.next();
	   			   System.out.println(fruit);
	   		   }
	   		 System.out.println("List items in reverse direction:");
	         while (itr.hasPrevious()) {
	             String fruit = itr.previous();
	             System.out.println(fruit);
	   		   
	       }
	}
	}


