package Inheritance;

class car{
	int a=10;
}

class honda extends car{
	int b=20;
}

class civic extends honda{
	int c = 30;
}

class audi extends car{
	int d = 40;  
}

public class Hybrid_Inheritance {  
	
	public static void main(String[] args)
	{
		civic cv = new civic();  
		System.out.println(cv.a);
		System.out.println(cv.b);
		System.out.println(cv.c);
//		System.out.println(cv.d);
		System.out.println("--------------");
		audi av = new audi();
		System.out.println(av.a);
		System.out.println(av.d);
		System.out.println("---------------");  
		honda h = new honda();
		System.out.println(h.a);
		System.out.println(h.b); 
		System.out.println("----------------"); 
		car c = new car();
		System.out.println(c.a);     
		
		
		
	}

}
