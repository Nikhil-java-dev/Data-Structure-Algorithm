package array;

public class Q12 {
	public static void main(String[] args) {
		int [] nums = {10, 18, 120, 25, 575, 90};
		printBiggestSmallest(nums);
		}
		
		public static void printBiggestSmallest(int [] a) {
			int big = a[0],          small = a[0];
			for(int i = 0; i < a.length; i++) {
				if(a[i] > big)
					big = a[i];
				else if(a[i] < small)
					small = a[i];
			}
			System.out.println("Big is : " + big);
			System.out.println("Small is : " + small);
		}
}

