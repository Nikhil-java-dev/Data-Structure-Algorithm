package array;

public class Q8 {
	public static void main(String[] args) {
		int [] nums = {10, 20, 130, 25, 575, 90};
		printBiggerThanAvg(nums);
		}
		
		public static int getSum(int [] a) {
			int sum = 0;
			for(int i = 0; i < a.length; i++) {
				sum = sum + a[i];
			}
			return sum;
	}
		
		public static void printBiggerThanAvg(int [] a) {
			int sum = getSum(a);
			int ave = sum / a.length;
			int count = 0;
			for(int i = 0; i < a.length; i++) {
				if(a[i] > ave) {
					System.out.println(a[i] + " ");
					count++;
				}
			}
			System.out.println("\nTotal count is: " + count);
		}
}
