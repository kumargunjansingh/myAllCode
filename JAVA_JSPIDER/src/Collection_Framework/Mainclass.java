package Collection_Framework;
import java.util.*;  


public class Mainclass {
	
	public static void main(String[] args)
	{
		
		TextBook b1 = new TextBook(192,"JAVA","Abhi",8,150.00);  
		TextBook b2 = new TextBook(233,"SQL","Sharth",2,120.00);  
		TextBook b3 = new TextBook(130,"WEB","Harish",4,120.00);  
		TextBook b4 = new TextBook(143,"DSA","Darshan",2,200.00);  
		TextBook b5 = new TextBook(443,"SPRING","Vinod",1,250.00);   
		
//		Store All the Book in ArrayList  
		
		ArrayList<TextBook> Booklist = new ArrayList<TextBook>(); 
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
//        System.out.println(Booklist.id+ "\t" + Booklist.title +"\t"+Booklist.author+"\t"+Booklist.edition+"\t"+Booklist.price); 
		
		 for (TextBook book : Booklist) {
	            System.out.println(book.id + "\t" + book.title + "\t" + book.author + "\t" + book.edition + "\t" + book.price);
	        }
	
		 
		 
		 
		 
		 
//		 filtering based on title  
//		 System.out.println("_".repeat(45));   
	     System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));  
	     System.out.println("ID\tTitle\tAuthor\tEdition\tprice");
	     System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));    
	     
	     for (TextBook book : Booklist) {
	    	 
	    	 if(book.title.equalsIgnoreCase("sql"))
	            System.out.println(book.id + "\t" + book.title + "\t" + book.author + "\t" + book.edition + "\t" + book.price);
	        }
	     
	     System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));  
	     System.out.println("ID\tTitle\tAuthor\tEdition\tprice");
	     System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));    
	     
	     for (TextBook book : Booklist) {
	    	 
	    	 if(book.id==143)
	            System.out.println(book.id + "\t" + book.title + "\t" + book.author + "\t" + book.edition + "\t" + book.price);
	        }
	     
//	     System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));  
//	     System.out.println("ID\tTitle\tAuthor\tEdition\tprice");
//	     System.out.println(String.join("", java.util.Collections.nCopies(45, "_")));    
	     
	     
//            for (TextBook book : Booklist) {
//	    	 
//	    	 if(book.author.equalsIgnoreCase("darshan")||book.title.equalsIgnoreCase("web"))
//	    	 {
//	    		 System.out.println(book.id + "\t" + book.title + "\t" + book.author + "\t" + book.edition + "\t" + book.price);
//	       
//            }
//            }
		 
	
	}
}  