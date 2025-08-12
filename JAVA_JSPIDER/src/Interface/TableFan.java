package Interface;

public class TableFan extends fan { 
	
	public TableFan(String b,String c,int p)
	{
		super(b,c,p);  
	}

	public static void main(String[] args)  
	{
		TableFan t1 = new TableFan("Bajaj","White",2800);  
		t1.fanDetails();  
		t1.on();  
		t1.IncSpeed();
		t1.DecSpeed();
		t1.off();
	}
	
}
