package recursion;

import java.util.Scanner;

public class PrintPascalTringle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the row...");
		int n = sc.nextInt();
		printPascalTringle(n);
		sc.close();
	}
	
	public static void printPascalTringle(int n) {
		int space = n;
		for(int i = 0; i <= n; i++) {
			for(int j = 1; j <= space; j++)
				System.out.print("  ");
			printPascal(i);
			space--;
			System.out.println();
		}
	}
	
	public static void printPascal(int n) {
		int comb = 1;
		System.out.printf("%-4d",comb);
		for(int i = 0; i < n; i++) {
			comb = comb * (n - i) / (i + 1);
			System.out.printf("%-4d", comb);
		}
		
	}
}
