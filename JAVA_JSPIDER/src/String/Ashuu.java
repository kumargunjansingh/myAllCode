package String;

public class Ashuu {
	public static void main(String[] args) {
		
		
		String s1 = "DEO";
		String s2 = "DEO";
		
		int n1 = s1.hashCode();      
		int n2 = s2.hashCode();      
		
		System.out.println(n1);
		System.out.println(n1);
		
		System.out.println(s1==s2);        
		System.out.println(s1.equals(s2));
		  
		
		String s3 = new String("ASHU");
		String s4 = new String("ASHU");
		
		
		int n3 = s3.hashCode();
		int n4 = s4.hashCode(); 
		
		System.out.println(n3);
		System.out.println(n4);
		
		
		System.out.println(s3==s4);         
		System.out.println(s3.equals(s4));  
		  
		
	}
	

}
