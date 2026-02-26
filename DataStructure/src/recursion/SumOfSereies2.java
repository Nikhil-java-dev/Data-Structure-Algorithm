package recursion;

import java.util.Scanner;

public class SumOfSereies2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int sum = getSum(n);
		System.out.println("Sum of series is: " + sum);
		sc.close();
	}
	
	public static int getSum(int n) {
		
		if(n > 1)
			return n * (n + 1) * getSum(n - 1);
		else
			return n * (n + 1);
	}
}
