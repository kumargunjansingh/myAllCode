package Collection_Framework;

public class TextBook_Comparable implements Comparable<TextBook_Comparable> {

	
	int id;                                                           
	 String title;
	 String author;
	 int edition;
	 double price; 
	 
	 public TextBook_Comparable(int id,String title,String author,int edition,double price)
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

	@Override
	public int compareTo(TextBook_Comparable b) {
		if(this.id>b.id)
		{
			return +1;
		}  
		else if(this.id<b.id)
		{
		return -1;
		}
		else                              
		{
			return 0;   
		}
	}
}
