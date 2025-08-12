package Java_Mock2;

interface printable
{
	void print();
}

interface scanable
{
	void scan();
}

class multipurposeprinter implements printable,scanable
{
	public void print()
	{
		System.out.println("printing the document");
	}
	public void scan()
	{
		System.out.println("scanning the document");
	} 
	
	
	
}

class students extends multipurposeprinter
{
	public void document()
	{
		System.out.println("Student have 100 page for printing in printer");
	}
}

class employee extends multipurposeprinter
{
	public void document()
	{
		System.out.println("employee have 200 page for printing in printer");
	}
}



public class combination_Of_multiple_and_hierachical_inheritance {
public static void main(String[] args)
{
	
	employee e = new employee();
	e.print();
	e.scan();
	e.document();
	
	
	
	
}
}
