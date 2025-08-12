package String;

public class StrBuilder {
	public static void main(String[] args)
	{
		StringBuilder sb1 = new StringBuilder();  
		System.out.println(sb1);
		StringBuilder sb2 = new StringBuilder("Test"); 
		System.out.println(sb2);
		StringBuilder sb3 = new StringBuilder("Test"); 
		
		int n1 = sb2.hashCode();
		int n2 = sb3.hashCode();  
		
		System.out.println(n1);
		System.out.println(n2);
		
		System.out.println(sb2.equals(sb3));
		System.out.println(sb2==sb3);
		
		System.out.println("---------------------");
		
		String s1 = sb2.toString();
		String s2 = sb3.toString();  
		
		System.out.println(s1.equals(s2));
		
		sb2.append('5');
		System.out.println(sb2);
		sb2.reverse();
		System.out.println(sb2);
		
	}

}
