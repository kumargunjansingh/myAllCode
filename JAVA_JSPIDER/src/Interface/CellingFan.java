package Interface;

public class CellingFan extends fan 
   {  
		public CellingFan(String b,String c,int p)  
		{
			super(b,c,p);  
		}  
		
		public static void main(String[] args)  
		{
			CellingFan c1 = new CellingFan("Crompton","Brown",3500);  
			c1.fanDetails();
			c1.on();
			c1.IncSpeed();
			c1.DecSpeed();
			c1.off();  
		}
	}


