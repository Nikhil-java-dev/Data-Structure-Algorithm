package assingmentArray;

public class Q47a {
	public static void main(String[] args) {
		//Scanner sc = new Scanner(System.in);
		int[] a = {10, 20, 30, 40, 50, 65, 60, 70};
		int secondMax = getSecongBiggest(a);
			System.out.print("Third Biggest is: " + secondMax);
	}
	
	public static int getSecongBiggest(int[] a) {
		long max = Long.MIN_VALUE;
		long secondMax = Long.MIN_VALUE;
		long thirdMax = Long.MIN_VALUE;
		for(int x : a) {
			if(x > max) {
				thirdMax = secondMax;
				secondMax = max;
				max = x;
			System.out.println(max);
			} else if(x > secondMax && x != max) {
				thirdMax = secondMax;
				secondMax = x;
				System.out.println("2nd" + secondMax);
			} else if(x > thirdMax && x != max && x != secondMax) {
				thirdMax = x;
			}
		}
			return thirdMax != Long.MAX_VALUE ? (int)thirdMax : (int)max;
	}
}
