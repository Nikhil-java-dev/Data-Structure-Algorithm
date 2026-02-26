package array;

public class CallByValue1 {
	public static void main(String[] args){
		int[] nums={10, 20, 30, 40, 50};
		displayValues(nums);
		change(nums);
		displayValues(nums);			
	}

	public static void change(int[] nums){
		nums=new int[]{1, 2, 3, 4, 5};
	}

	public static void displayValues(int[] arr){
		for(int x:arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

}