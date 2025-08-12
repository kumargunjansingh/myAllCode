package String;

public class Main2 {
  
	public static void main(String[] args)  
	{
		System.out.println("main method started"); 
		String str1 = new String("developer");   
		int n = str1.length();
		System.out.println(n);  
		char c1 = str1.charAt(3);
		System.out.println(c1);
//		int n1 = str1.indexOf('e');  
//		System.out.println(n1); 
		int n1 = str1.indexOf('e');
		System.out.println(n1);
		
	}
	
	
	
}
