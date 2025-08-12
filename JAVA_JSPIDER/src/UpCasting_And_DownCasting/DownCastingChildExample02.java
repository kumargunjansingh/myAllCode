package UpCasting_And_DownCasting;

class ParentClass02 {
	
	void parentClassMethod() {
		System.out.println("Inside ParentClass Instance Method.");
	}
} 


public class DownCastingChildExample02 extends ParentClass02{          
                                                                 
	                   
	void childClassMethod() {                                    
		System.out.println("Inside ChildClass Instance Method.");         
	}  
	  
	public static void main(String[] args) {              
		ParentClass02 obj = new DownCastingChildExample02();        
		((DownCastingChildExample02) obj).childClassMethod();	
		obj.parentClassMethod();
		
	}                                                          
}           