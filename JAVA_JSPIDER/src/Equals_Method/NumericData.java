package Equals_Method;

public class NumericData {

private int value;
	
	NumericData(int value)
	{
		this.value=value;
	}

	public int hashCode() {
		return value;  
	}
	
	public boolean equals(Object arg)
	{
		return this.hashCode()==arg.hashCode();      			
	}
	
	public String toString()
	{
		return "" +value;
	}
	
}
