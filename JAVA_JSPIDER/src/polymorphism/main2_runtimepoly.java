package polymorphism;

public class main2_runtimepoly {
	public static void main(String[] args)
	{
		
		person perc = new employee();
		
//	runtime polymorphism                 
		perc.showDetails();
		
		ram r = new ram();
		
		r.dowork(perc);                     
		
	
	}
}
