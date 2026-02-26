package recursion;

import java.util.Scanner;

public class Factorial {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		sc.close();
		if(n < 0) {
			System.out.println("invalid!");
			return;
		}
		int fact = getFact(n);
		System.out.println(n + "! = " + fact);
	}
	
	public static int getFact(int n) {
		
		if(n > 1)
			return n * getFact(n - 1);
		else
			return 1;
	}
}
