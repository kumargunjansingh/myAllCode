package Constructor;
import java.util.*;          

class order{
	int id;
	double order_price;  
	int quantity;
	String order_date;  
	
	order(double arg2,int arg3,String arg4) 
	{
		id =(int)(Math.random()*100000);   
		order_price=arg2;
		quantity=arg3;
		order_date=arg4;    
	}
	
	void display()
	{
		System.out.println("id:"+id+ " \nprice:"+order_price+" \nQuantity:"+quantity+" \norder_date:"+order_date);
	}
}

public class Order_orderid_auto_gen_main {
	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);   
		System.out.println("Enter total price");    
		double price = sc.nextDouble();  
		System.out.println("Enter total quality");  
		int qty = sc.nextInt();  
		System.out.println("enter date of order in format dd/mm/yy");     
		String date = sc.next();    
		
		order ord1 = new order(price,qty,date); 
		ord1.display();  
		
		
		
	}
}
