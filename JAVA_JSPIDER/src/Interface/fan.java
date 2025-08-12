package Interface;

public class fan implements Iswitch,IRegulator {
	
	String brand,color;
	int price;
	
	public fan(String brand,String color,int price)
	{
		this.brand = brand;
		this.color = color;
		this.price = price;
	
	}
	
	void fanDetails()
	{
		System.out.println("Brand= "+ this.brand);  
		System.out.println("Color= "+ this.color);  
		System.out.println("Price= "+ this.price);
	}

	
	public void IncSpeed()
	{
		System.out.println("Speed Increased");
	}
    
	public void DecSpeed()
	{
		System.out.println("Speed Decreased ");
	}

	public void on()
	{
		System.out.println("is now on");
	}
	
	public void off()
	{
		System.out.println("is now off");
	}
}  


