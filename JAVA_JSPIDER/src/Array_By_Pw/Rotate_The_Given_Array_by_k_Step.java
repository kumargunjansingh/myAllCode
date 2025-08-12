package Array_By_Pw;
import java.util.*;

public class Rotate_The_Given_Array_by_k_Step {
	
	static void swap(int [] arr,int i,int j)
	{
		int temp = arr[i];
	    arr[i]=arr[j];
	    arr[j]=temp;
	}
	
	
	static void reverseArray(int[] arr,int i,int j)
	{
  
		while(i<j)
		{
			swap(arr,i,j);
			i++;
			j--;  
			 
		}
	}  
	
	static void reverseArrayKTimes(int[] arr,int k)
	{
		int n = arr.length;  
	     k = k%n;  
	     
	     reverseArray(arr,0,n-k-1);
	     reverseArray(arr,n-k,n-1);
	     reverseArray(arr,0,n-1);
		
		
	}
	
	static void printArray(int[] arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
	}
	
	public static void main(String[] args)
	{
		
		int [] arr = {1,2,3,4,5};  
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of rotation");
		int k = sc.nextInt();
		
		reverseArrayKTimes(arr,k);
		
		
		printArray(arr);
		
		
		
	}

}
