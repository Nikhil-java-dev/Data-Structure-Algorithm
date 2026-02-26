package recursion;

import java.util.Scanner;

public class Fibonacci {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the numbeer...");
		int n = sc.nextInt();
		int fibo = fib(n);
		System.out.println(" your fib series is: " + fibo);
		sc.close();
}

	public static int fib(int n) {
		if(n == 0 || n== 1) return n;
		return fib(n-1) + fib(n - 2);
	}
}
