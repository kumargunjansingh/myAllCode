package multithreading;

class DemoThread extends Thread
{
	public void run()
	{
		for(int a=1;a<=5;a++)
		{
			System.out.println("Demothread..");
		}
	}
}

public class Extending_Thread_Class {

	public static void main(String[] args)
	{
		
		System.out.println("Program Starts..");  
		DemoThread d1 = new DemoThread();   
		d1.start();  
		
		for(int a=1;a<=5;a++)
		{
			System.out.println("main thread..");
		}
	
		System.out.println("Program Ends..");
		
		
	}
	
}
