package JAVA_MOCK;
interface aeroplane
{
	abstract void color();
	abstract void height();  
}

class passengerplane implements aeroplane
{
	
	public void color()
	{
		System.out.println("passengerplane Color is White");
	}
	
	public void height()
	{
		System.out.println("pp flys on 13000ft");
	} 
	
	public void carry()
	{
		System.out.println("It carrys passenger");
	}
	public void pilot()
	{
		System.out.println("there is need of 2 pilot");
	}
	
}

//class fighterplane extends passengerplane implements aeroplane
//{
//	public void color()
//	{
//		System.out.println("fp Color is green");
//	}
//	
//	public void height()
//	{
//		System.out.println("fp flys on 9000ft");
//	}  	
//	public void carry()
//	{
//		System.out.println("It carrys goods");
//	}
//	public void pilot()
//	{
//		System.out.println("there is need of 2 pilot");
//	}
//}

public class Abstraction_Using_Loose_Coupling {
public static void main(String[] args)
{  
	
	aeroplane pp = new passengerplane();

	pp.color();
	pp.height();
//	((passengerplane)pp).carry();
//	((passengerplane)pp).pilot();     

	
	
}
}
