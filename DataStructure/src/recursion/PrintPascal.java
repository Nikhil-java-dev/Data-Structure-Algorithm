package recursion;

import java.util.Scanner;

public class PrintPascal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the row...");
		int n = sc.nextInt();
		printPascal(n);
		sc.close();
	}
	
	public static void printPascal(int n) {
		int comb = 1;
		System.out.print(comb + "\t");
		for(int i = 0; i < n; i++) {
			comb = comb * (n - i) / (i + 1);
			System.out.print(comb + "\t");
		}
		
	}
}

