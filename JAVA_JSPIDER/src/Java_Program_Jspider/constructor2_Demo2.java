package Java_Program_Jspider;

  class demo2{
	  int x;
	  
	  demo2()
	  {
		  System.out.println("running Demo class constructor"); 
		  x=100;
	  }
	  
	  
	  
  }




public class constructor2_Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		demo2 d1 = new demo2();
		System.out.println("x values is: "+d1.x);   
		

		System.out.println(new demo2().x);
		
		
		
	}

}
