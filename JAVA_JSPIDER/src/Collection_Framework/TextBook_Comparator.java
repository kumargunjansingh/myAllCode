package Collection_Framework;

public class TextBook_Comparator {  
	
	
	 int id;
	 String title;
	 String author;
	 int edition;
	 double price; 
	 
	 public TextBook_Comparator(int id,String title,String author,int edition,double price)
	 {
		 this.id = id;
		 this.title = title;
		 this.author = author;
		 this.edition = edition;
		 this.price = price; 
		 
	 }

	@Override
	public String toString() {
		return "TextBook [id=" + id + ", title=" + title + ", author=" + author + ", edition=" + edition + ", price="
				+ price + "]";
		
		
		
	}

	
}
