package Interface;

public class LedTv extends Tv {

	LedTv(String m,int s,int p)
	{
		super(m,s,p);
	} 
	
	public static void main(String[] args)  
	{
		LedTv l1 = new LedTv("Sony",55,45000);  
		l1.TvDetails();
		l1.on();
		l1.off();  
	}
}
