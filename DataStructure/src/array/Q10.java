package array;

public class Q10 {
	public static void main(String[] args) {
		int [] nums = {10, 20, 130, 25, 575, 90};
		printSum(nums);
		}
		
		public static void printSum(int [] a) {
			int sum = 0;
			for(int i = 0; i < a.length; i++) {
				if(a[i] % 2 == 1)
					sum = sum + a[i];
				System.out.println("Sum is : " + sum);
			}
		}
}

