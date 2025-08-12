package Interface;

public class Tv implements Iswitch{
	
	String model;
	int size,price;  
	
	public Tv(String model,int size,int price)
	{
		this.model = model;
		this.size = size;
		this.price = price;  
	}
	
	void TvDetails()
	{
		System.out.println("model= " +this.model);  
		System.out.println("size= " +this.size);
		System.out.println("price" +this.price);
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
