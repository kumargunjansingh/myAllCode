package multithreading;

class ExampleThread implements Runnable
{
	public void run()
	{
		for(int x=1;x<=5;x++)
		{  
			Thread th = Thread.currentThread();
			System.out.println("ID:"+th.getId()+" Name:"+th.getName()+" Priority:"+th.getPriority()); 	
		}
	}
}


public class Assign_Thread_Property {
	public static void main(String[] args)
	{
		ExampleThread et1 = new ExampleThread();
		Thread t1 = new Thread(et1);
		t1.setName("a25");
		t1.setPriority(10);  
		
		ExampleThread et2 = new ExampleThread();
		Thread t2 = new Thread(et2);
		t2.setName("m17");
		t2.setPriority(1);  
		t1.start();
		t2.start();

		
	}

}
