package Abstraction;
abstract class parent
{
	abstract void m1();
	abstract void m2(); 
	abstract void m3();
	abstract void m4(); 
	
}

abstract class child extends parent
{
	void m1()
	{
		System.out.println("M1 Method");
	}
	void m2()
	{
		System.out.println("M2 Method");
	}

}


public class Abstraction2 {
	public static void main(String[] args)
	{
		
	}

}
