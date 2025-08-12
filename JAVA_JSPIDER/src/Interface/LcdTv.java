package Interface;

public class LcdTv extends Tv{   
	LcdTv(String m,int s,int p)
	{
		super(m,s,p);  
	}

	public static void main(String[] args)
	{
		LcdTv l1 = new LcdTv("Samsung",42,39600);
		l1.TvDetails();
		l1.on();
		l1.off();
	}
}
