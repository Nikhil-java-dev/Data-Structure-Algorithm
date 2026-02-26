package assingmentArray;

public class Q45 {
	public static void main(String[] args) {
		//Scanner sc = new Scanner(System.in);
		int[] a = {10, 20, 30, 40, 50, 65, 60, 70};
		int secondMax = getSecongBiggest(a);
			System.out.print("Second Biggest is: " + secondMax);
	}
	
	public static int getSecongBiggest(int[] a) {
		long max = Long.MIN_VALUE;
		long secondMax = Long.MIN_VALUE;
		for(int x : a) {
			if(x > max) {
				secondMax = max;
				max = x;
			System.out.println(max);
			} else if(x > secondMax && x != max) {
				secondMax = x;
				System.out.println("2nd" + secondMax);
			}
		}
		
		return secondMax != Long.MAX_VALUE ? (int)secondMax : (int)max;
	}
}
