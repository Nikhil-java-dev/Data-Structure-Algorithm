package array;

public class Q11 {
	public static void main(String[] args) {
		int [] nums = {10, 18, 120, 25, 575, 90};
		printSumDivideBy3(nums);
		}
		
		public static void printSumDivideBy3(int [] a) {
			int sum = 0;
			for(int i = 0; i < a.length; i++) {
				if(a[i] % 3 == 0)
					sum = sum + a[i];
				System.out.println("Sum is : " + sum);
			}
		}
}

