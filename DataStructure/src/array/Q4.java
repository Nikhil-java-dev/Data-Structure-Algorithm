package array;

public class Q4 {
	public static void main(String[] args) {
		int [] nums = {10, 20, 30, 25, 75, 90};
			accessEvenCount(nums);
		}
		
		public static void accessEvenCount(int [] a) {
			for(int i = a.length - 1; i >= 0 ; i--) {
					System.out.print(a[i] + " ");
				}
		}
}
