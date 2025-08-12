package Array_By_Pw;

public class Array3_Find_First_Repeating_Value_In_Array {
	
	static int firstrepearValue(int[] arr)
	{
		
       
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					return arr[i];
					
				}
			}
		}
		return -1;
	}
	
	public static void main(String[] args)
	{
		int[] arr = {1,5,3,4,6,3,4}; // 3
		
		System.out.println(firstrepearValue(arr));  
		

		
		
	}

}
