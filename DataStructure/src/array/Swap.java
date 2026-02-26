package array;

public class Swap {
	public static void main(String[] args){
		
		int[] nums={10, 20, 30, 40, 50};

		System.out.println("Before Swap array elements are: ");
		displayValues(nums);
		int i=1,	j=3;
		int temp=nums[i];
		nums[i]=nums[j];
		nums[j]=temp;
		System.out.println("After Swap array elements are: ");
		displayValues(nums);			
	}
	public static void displayValues(int[] arr){
		for(int x:arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

}