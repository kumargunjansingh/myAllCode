package Non_Primitive_Data_Type;

public class Bike {  
	
	String name,color;
	int price;
	public Bike(String name,String color,int price)
	{
		this.name = name;
		this.color = color;
		this.price = price;
	}  
 
	public static void main(String[] args)  
	{
		Bike b1 = new Bike("z900","Green",1345000);  
		Bike b2 = new Bike("Interceptor","Black",345000);  
		Bike b3 = new Bike("Hayabusa","White",2465000);
		
		Bike x[] = {b1,b2,b3};    
		
		for(int i=0;i<x.length;i++)    
		{
			System.out.println(x[i].name+" "+x[i].color+" "+x[i].price); 
		}
	}      
}          