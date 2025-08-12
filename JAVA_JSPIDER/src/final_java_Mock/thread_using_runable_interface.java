package final_java_Mock;

class demothread implements Runnable
{
	public void run()
	{
		for(int i=0;i<5;i++)
		{
			System.out.println("Demothread");
		}
	}
}

public class thread_using_runable_interface {
	public static void main(String[] args) {
		
		demothread dt = new demothread();
		Thread t1 = new Thread(dt);
		t1.start();
		
		for(int i=0;i<5;i++)
		{
			System.out.println("Main Thread");
		}
		
		System.out.println("Program done");
	
		
		
		
	}
}