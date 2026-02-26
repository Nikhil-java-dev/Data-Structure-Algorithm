package array;

public class Q3 {
	public static void main(String[] args) {
		int [] nums = {10, 20, 30, 25, 75, 90};
			accessEvenCount(nums);
		}
		
		public static void accessEvenCount(int [] a) {
			int count = 0;
			for(int i = 0; i < a.length; i++) {
				if(a[i] % 2 == 0) {
					System.out.print(a[i] + " ");
					count++;
				}
			}
			System.out.println("\nTotal count is: " + count);
		}
	}
