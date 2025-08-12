package Array_By_Pw;
import java.util.*;

public class Array2_Taking_Input_InArray {
	
	static void printArray(int[] arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
	}
	
	
	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of Array");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter Array Element");
		
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		
		System.out.println("Display Array Element");
		printArray(arr);
		
		System.out.println("trying to copy arr to arr_2");
		
//		Copied Array
		int[] arr_2 = arr;
		
		printArray(arr_2);
	
		
//		System.out.println("Changing Some Value Of arr_2");
		
		arr_2[0]=0;
		arr_2[1]=0;
		
		System.out.println("After Changing Some Value Of arr_2");
		
		printArray(arr_2);
		
System.out.println("After Changing Some Value Of arr_2");
		
		printArray(arr);
		
//		clone
//		copyOf()
//		copyofRange()
		
		
		
	}

}
