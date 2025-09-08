package arrays;

public class Array6 {
	
	public static void Swap(int[] arr)
	{
		
		for(int i=0; i<arr.length-1; i+=2)
		{
			int temp = arr[i];
			arr[i]=arr[i+1];
			arr[i+1] = temp;
			
		}
	}

	public static void main(String[] args) {
		
		System.out.println("Program for Swaping every alternate element in Given Array:\n");
		
		int [] arr = {10,51,4,5,7,8};
		
		System.out.println("before Sapping:");
		for(int i:arr)
		{
			System.out.println(i);
		}
		Swap(arr);
		
		System.out.println("After Sapping:");
		for(int i: arr)
		{
			System.out.println(i);
		}
	}

}
