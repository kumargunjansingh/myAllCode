
interface father
{
	default void care()
	{
		System.out.println("father-care");
	}
}

interface  mother 
{
	abstract void care();
	

}

class son implements father, mother
{
	public void care()
	{
		System.out.println("father-mother care");
	}
}



public class inteface {

}
