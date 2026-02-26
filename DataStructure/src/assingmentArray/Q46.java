package assingmentArray;

public class Q46 {
	public static void main(String[] args) {
		//Scanner sc = new Scanner(System.in);
		int[] a = {80, 80, 43, 50, 38, 39, 63, 58, 80};
		int secondMin = getSecongSmallest(a);
			System.out.print("Second smallest is: " + secondMin);
	}
	
	public static int getSecongSmallest(int[] a) {
		long min = Long.MAX_VALUE;
		long secondMin = Long.MAX_VALUE;
		for(int x : a) {
			if(x < min) {
				secondMin = min;
				min = x;
			System.out.println(min);
			} else if(x < secondMin && x != min) {
				secondMin = x;
				System.out.println("2nd" + secondMin);
			}
		}
		if(secondMin != Long.MAX_VALUE)
			return (int)secondMin;
		else
			return (int)min;
		//return secondMin;
	}
}
