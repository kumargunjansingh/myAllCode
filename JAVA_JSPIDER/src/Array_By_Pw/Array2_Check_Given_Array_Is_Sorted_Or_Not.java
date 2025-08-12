package Array_By_Pw;

public class Array2_Check_Given_Array_Is_Sorted_Or_Not {
	
	static boolean sorted(int[] arr)
	{
		
         boolean sor = true;
		
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]<arr[i-1])
			{
				sor=false;
				break;
			}
					}
		return sor;
	}
	
	public static void main(String[] args)
	{
		int[] arr = {1,2,3,4,5};
		
		System.out.println(sorted(arr));
		
		
		
	}

}
