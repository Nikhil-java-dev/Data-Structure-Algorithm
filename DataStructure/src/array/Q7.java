package array;

public class Q7 {
	public static void main(String[] args) {
		int [] nums = {10, 20, 130, 25, 575, 90};
		int ave = getAverage(nums);
		System.out.println("Average is: " + ave);
		}
		
		public static int getAverage(int [] a) {
			int sum = 0;
			for(int i = 0; i < a.length; i++) {
				sum = sum + a[i];
			}
			return sum / a.length;
		}
}
