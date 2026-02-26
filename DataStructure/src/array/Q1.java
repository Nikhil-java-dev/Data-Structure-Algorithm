package array;

public class Q1 {
	public static void main(String[] args) {
		int [] nums = {10, 20, 30, 25, 75, 90};
		accessEvenIndex(nums);
	}
	
	public static void accessEvenIndex(int [] a) {
		for(int i = 0; i < a.length; i++) {
			if(i % 2 == 0)
				System.out.print(a[i] + " ");
		}
		System.out.println();
	}
}
