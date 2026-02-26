package assingmentArray;

public class FibonacciWithMemoization {
	static int[] fibMemo;
	public static void main(String[] args) {
		int n = 0;
		int fib = fib(n);
		System.out.println(n + "th Fib is: " + fib);
	}
	
	public static int fib(int n) {
		if(n < 2)
			return n;
		fibMemo = new int[n + 1];
		fibMemo[0] = 0;
		fibMemo[1] = 1;
		int fib = getFib(n);
		return fib;
	}
	
	public static int getFib(int n) {
		if(n == 0 || n == 1)
			return n;
		if(fibMemo[n] != 0)
			return fibMemo[n];
		fibMemo[n] = getFib(n - 1) + getFib(n - 2);
		return fibMemo[n];
	}
}
