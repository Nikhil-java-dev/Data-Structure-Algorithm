package recursion;

import java.util.Scanner;

public class Biggest {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number!!");
		int a = sc.nextInt();
		int big = a;
		char c;
		do {
			System.out.println("Enter next number!!!");
			int b = sc.nextInt();
			big = getBig(big, b);
			System.out.println("Press y / Y to continue...");
			c = sc.next().charAt(0);
		} while(c == 'y' || c == 'Y');
		
		System.out.println("Biggest number is: " + big);
		sc.close();
	}

	public static int getBig(int a, int b) {
		return a > b ? a : b;
	}

}
