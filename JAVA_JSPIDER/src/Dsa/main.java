package Dsa;

public class main {
	public static void main(String[] args)
	{
		
		LinkedListImpln l = new LinkedListImpln();
		l.insert(10);
		l.insert(56);
		l.insert(34);
		l.insert(43);
		l.insert(21);
		
		l.displayLL();
		l.deleteNode(4);
		
		l.displayLL();
		
	}

}
 
