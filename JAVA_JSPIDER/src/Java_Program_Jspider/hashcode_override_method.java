package Java_Program_Jspider;

class d1{
	
	public int hashCode() {
		return 1232345;  
	}
	
}



public class hashcode_override_method {
	
	public static void main(String[] args)
	{
		d1 de = new d1();
		d1 dd = new d1();
	    d1 ds = new d1();  
	    
		int n1 = de.hashCode();
		int n2 = dd.hashCode();
		int n3 = ds.hashCode();
		System.out.println(n1);
		System.out.println(n2);
		System.out.println(n3);
		
		
	}

}
