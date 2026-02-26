package array;

public class Q2 {
	public static void main(String[] args) {
		int [] nums = {10, 20, 30, 25, 75, 90};
		accessEven(nums);
	}
	
	public static void accessEven(int [] a) {
		for(int x:a) {
			if(x % 2 == 0)
				System.out.print(x + " ");
		}
		System.out.println();
	}
}

