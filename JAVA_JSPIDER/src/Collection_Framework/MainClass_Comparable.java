package Collection_Framework;

import java.util.ArrayList;
import java.util.Collections;

public class MainClass_Comparable {

	public static void main(String[] args)
	{
		
		TextBook_Comparable b1 = new TextBook_Comparable(192,"JAVA","Abhi",8,150.00);  
		TextBook_Comparable b2 = new TextBook_Comparable(233,"SQL","Sharth",2,120.00);  
		TextBook_Comparable b3 = new TextBook_Comparable(130,"WEB","Harish",4,120.00);  
		TextBook_Comparable b4 = new TextBook_Comparable(143,"DSA","Darshan",2,200.00);  
		TextBook_Comparable b5 = new TextBook_Comparable(443,"SPRING","Vinod",1,250.00);   
		
//		Store All the Book in ArrayList  
		
		ArrayList<TextBook_Comparable> Booklist = new ArrayList<TextBook_Comparable>(); 
		Booklist.add(b1);
		Booklist.add(b2);
		Booklist.add(b3);
		Booklist.add(b4);
		Booklist.add(b5);   
		
		System.out.println("Book Details");
//        System.out.println("_".repeat(45));
		System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));  
        System.out.println("ID\tTitle\tAuthor\tEdition\tprice");	      
		System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));

		
		 for (TextBook_Comparable book : Booklist) {
	            System.out.println(book.id + "\t" + book.title + "\t" + book.author + "\t" + book.edition + "\t" + book.price);
	        }
	
	     

	     
		 Collections.sort(Booklist);

//       System.out.println("_".repeat(45));
		System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));  
       System.out.println("ID\tTitle\tAuthor\tEdition\tprice");	      
		System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));

		 for (TextBook_Comparable book : Booklist) {
	            System.out.println(book.id + "\t" + book.title + "\t" + book.author + "\t" + book.edition + "\t" + book.price);
	        }
	
		 
		 
	}
	
}
