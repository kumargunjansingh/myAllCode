package multithreading;

class sampleThread implements Runnable
{
	public void run()
	{
		for(int a=1;a<=5;a++)
		{
			System.out.println("sampleThread..");
		}
	}
}

public class Implementing_Runnable_Interface {
	public static void main(String[] args)
	{
		
		System.out.println("program Strats..");
		sampleThread st = new sampleThread();  
		Thread t1 = new Thread(st);  
		t1.start();  
		for(int a=1;a<=5;a++)
		{
			System.out.println("MainThread..");
		}
		System.out.println("program Ends");
		
		
	}

}
