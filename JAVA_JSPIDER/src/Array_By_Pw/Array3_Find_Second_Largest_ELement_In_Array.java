package Array_By_Pw;

public class Array3_Find_Second_Largest_ELement_In_Array {
	public static void main(String[] args)
	{
		
//		int[] arr = {9,8,9,6,9,5,8};  
//		int max=0;
//		int min =0;
//		
//		for(int i=0;i<arr.length;i++)
//		{
//			for(int j=i+1;j<arr.length;j++)
//			{
//				if(arr[i]>arr[j])
//				{
//					max=arr[i];
//				}
//			}
//		}
//		
//		for(int i=0;i<arr.length;i++)
//		{
//			if(arr[i]<max)
//			{
//				min=arr[i];
//			}   
//		}
//		
//		System.out.println(min);
//		
		int[] arr = {9,8,9,6,9,5,8};  
		int max=arr[0];
		int min=arr[0];
		for(int i=1; i<arr.length; i++) {
			if(arr[i]>max) {
				min=max;
				max=arr[i];
				
			}
		}
		
		
		
	}
}  
