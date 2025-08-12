package Interface;
interface IFather
{
	abstract void care();            
}
interface Imother
{
	abstract void care();  
}

class son implements IFather,Imother 
{
	son()
	{
		System.out.println("son");      
	}
	public void care()
	{
		System.out.println("father-mother care");          
	}
}

public class Interface_Prog1 {  
	public static void main(String[] args) 
	{
		son s1 = new son();  
		s1.care();                  
	}
}
