package array;

public class Q5 {
	public static void main(String[] args) {
		int [] nums = {10, 20, 130, 25, 575, 90};
			printCount(nums);
		}
		
		public static void printCount(int [] a) {
			int count = 0;
			for(int i = 0; i < a.length; i++) {
				if(a[i] > 99 && a[i] < 1000) {
					System.out.print(a[i] + " ");
					count++;
				}
			}
			System.out.println("\nTotal count is: " + count);
		}
}

