package Array_By_Pw;

import java.util.Arrays;

public class Array2_Smallest_And_Largest_Element_In_Array_Form {   
	
	static int[] Smalest_and_Largest(int[] arr)
	{
		
		Arrays.sort(arr);
		
		int[] ans = {arr[0],arr[arr.length-1]};  
		
		return ans;  
		
		
	}
	
	public static void main(String[] args)
	{
		
		int[] arr = {1,8,12,7,3,6};   
		
		int[] ans1 = Smalest_and_Largest(arr);
		
		System.out.println("smallest element "+arr[0]);
		System.out.println("largest element "+arr[arr.length-1]);
		
//		Kth smallest Element And Kth Largest --> Assignment
		
		
		}
		
		
	}

