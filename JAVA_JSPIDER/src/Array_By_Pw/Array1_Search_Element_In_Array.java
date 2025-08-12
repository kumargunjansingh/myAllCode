package Array_By_Pw;
import java.util.*;   

public class Array1_Search_Element_In_Array {
	
	static int search(int[] arr,int x)
	{
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==x)
			{
				return i;
			}
		
		}
		return -1;
	}
	

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int[] arr = {1,5,3};
		System.out.println("Enter Searching Element");  
		int a = sc.nextInt(); 
		System.out.println(search(arr,a));
		
	}
}  