package recursion;

public class Sum {
	public static void main(String[] args) {
		int sum = getSum(5);
		System.out.println(sum);
	}
	
	public static int getSum(int n) {
		if(n > 1)
			return n * + getSum(n - 1);
		else
			return n;
	}
}
