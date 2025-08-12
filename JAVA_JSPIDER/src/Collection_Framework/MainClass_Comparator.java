package Collection_Framework;

import java.util.*;

public class MainClass_Comparator {
	
	public static void main(String[] args)
	{

	TextBook_Comparator b1 = new TextBook_Comparator(192,"JAVA","Abhi",8,150.00);  
	TextBook_Comparator b2 = new TextBook_Comparator(233,"SQL","Sharth",2,120.00);  
	TextBook_Comparator b3 = new TextBook_Comparator(130,"WEB","Harish",4,120.00);  
	TextBook_Comparator b4 = new TextBook_Comparator(143,"DSA","Darshan",2,200.00);  
	TextBook_Comparator b5 = new TextBook_Comparator(443,"SPRING","Vinod",1,250.00);   
	
//	Store All the Book in ArrayList  
	
	ArrayList<TextBook_Comparator> Booklist = new ArrayList<TextBook_Comparator>(); 
	Booklist.add(b1);
	Booklist.add(b2);
	Booklist.add(b3);  
	Booklist.add(b4);
	Booklist.add(b5);    
	  
	System.out.println("Book Details");
//  System.out.println("_".repeat(45));
	System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));  
  System.out.println("ID\tTitle\tAuthor\tEdition\tprice");	      
	System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));

	 for (TextBook_Comparator book : Booklist) {
          System.out.println(book.id + "\t" + book.title + "\t" + book.author + "\t" + book.edition + "\t" + book.price);
      }
	 
	 System.out.println();
	 System.out.println();
	 System.out.println();  
	  
	 
	 Collections.sort(Booklist,new idComparator());
	 
	 System.out.println("Sorting Based On Id");
	//  System.out.println("_".repeat(45));
		System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));  
	    System.out.println("ID\tTitle\tAuthor\tEdition\tprice");	      
		System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));

		 for (TextBook_Comparator book : Booklist) {
	          System.out.println(book.id + "\t" + book.title + "\t" + book.author + "\t" + book.edition + "\t" + book.price);
	      }  
		 
		 
		 System.out.println();
		 System.out.println();
		 System.out.println();  
		  
		 
		 
         
		Collections.sort(Booklist, new titleComparator());
		 
		 
         
		 
		 System.out.println("Sorting Based On title");
		//  System.out.println("_".repeat(45));
		 System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));  
		 System.out.println("ID\tTitle\tAuthor\tEdition\tprice");	      
		 System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));

		 for (TextBook_Comparator book : Booklist) {
		          System.out.println(book.id + "\t" + book.title + "\t" + book.author + "\t" + book.edition + "\t" + book.price);
		     }
		 
		 
		 
		 
		 Collections.sort(Booklist, new PriceComparator());
	
		 
		 System.out.println("Sorting Based On price");
		 System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));  
		 System.out.println("ID\tTitle\tAuthor\tEdition\tprice");	      
		 System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));
	   
				for (TextBook_Comparator book : Booklist) {
			          System.out.println(book.id + "\t" + book.title + "\t" + book.author + "\t" + book.edition + "\t" + book.price);
			     }


				
	}
}