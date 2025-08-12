package Java_Mock2;
import java.util.*;

public class list_sort_the_data_acc_des_order {
	public static void main(String[] args)
	{
		
		ArrayList al = new ArrayList();
		al.add(15);
		al.add(105);
		al.add(5);
		al.add(1);
		al.add(215);
		al.add(215);
		
		Collections.sort(al,new List_Accending());
		
		for(Object p:al)
		{
			System.out.println(p);
		}
		
		
		System.out.println("------------------"); 
		
		Collections.sort(al,new List_Dec());
		
//		Collections.reverse(al);  
		
		for(Object p:al)
		{
			System.out.println(p);
		}
		
	}

}
