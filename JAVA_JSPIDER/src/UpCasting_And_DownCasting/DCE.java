package UpCasting_And_DownCasting;  

class father10
{
	
	
   void title()
	{
		System.out.println("Singh");
	}  
}

class child10 extends father10
{
	
	void title()
	{
		System.out.println("shing-shab");
	} 
	
    void name()	
    {
    	System.out.println("Anubhav-Singh");
    }
}

public class DCE {
	public static void main(String[] args)
	{
	
	father10 ft = new child10(); 
	ft.title();            

	((child10) ft).name();     
	
	
	}
}
