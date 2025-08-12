package constructor_chaining;

class vehicle
{
	String model,color;
	int price;
	
	vehicle(String m, String c, int p){
//		super();
		this.model=m;                                                                                                      
		this.color=c; 
		this.price=p;
	}
}
	class bike extends vehicle
	{
		bike(String m, String c, int p)
		{
			super(m,c,p);  
		}                               
	}
	
	
	
public class main {
 
	public static void main(String[] args)
	{
		
		bike b1 = new bike("z900","blue",135000); 
		
		System.out.println("model: "+b1.model+" color:"+b1.color+" price:"+b1.price);
		
		
		
	}
	
	
}
