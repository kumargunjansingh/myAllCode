
class vehicle
{
	  String name;
	  int price;  
	  int no;
	  
	  vehicle(String name,int price,int no)
	  {
		  this.name=name;
		  this.price=price;
		  this.no=no;
	  }
}
	  class ship extends vehicle
	  {
		  
		  ship(String n,int p,int no)
		  {
			  super(n,p,no);
		  }
		  
		  void details()
		  {
//			     System.out.println("name: "+n+"price:"+p+"no: "+no);
		  }
		 
	  }
	  


public class inheritance {
	public static void main(String[] args)  
	{
		
		
		ship b = new ship("Apache",7000,961);      
	   b.details();
		
	}
	

}
