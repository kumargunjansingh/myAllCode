package Array_By_Pw;
public class Array_4_Reverse_Of_Array {
	
//	static void swap(int[] arr, int i,int j)
//	{
//		int temp = arr[i];
//		arr[i]=arr[j];
//		arr[j]=temp;  
//		
//	}
//	
//	static void reverseArray(int[] arr)
//	{
//		int i=0;
//		int j= arr.length-1;   
//		
//		while(i<j)
//		{
//			swap(arr,i,j);
//			i++;
//			j--;
//			 
//		}
//		
//
//	}
//	
//	static void printArray(int[] arr)
//	{
//		for(int i=0;i<arr.length;i++)
//		{
//			System.out.println(arr[i]);
//		}
//	}
//	
//	public static void main(String[] args)
//	{
		
//		int[] arr = {1,2,3,4,5};
//		
// 
//		reverseArray(arr);  
//		
//		printArray(arr);
//		
//		
//		
//		
//		
//	}
		
		public static void reverse(int [] arr)
		{
			int i=0;
			int j=arr.length-1;
			
			while(i<j)
			{
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;  
				i++;
				j--;
				
				
			}
			
		}
		
		public static void main(String[] args)
		{
			int [] arr = {1,2,3,4,5};
			
			
			reverse(arr);
			
			for(int i=0;i<arr.length;i++)
			{
				System.out.println(arr[i]);
			}
			
		}
		
		

}
