package multithreading;

public class ThreadProperties {
	public static void main(String[] args)
	{
		System.out.println("program starts..");  
		for(int a=1;a<=7;a++)
		{
			Thread th = Thread.currentThread();  
			System.out.println("ID:"+th.getId()+" Name:"+th.getName()+" Priority:"+th.getPriority()); 		
		}
		System.out.println("Program Ends..");
	}  

}
