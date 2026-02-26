package recursion;

import java.util.Scanner;

public class Combination {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number...");
		int n = sc.nextInt();
		System.out.println("Enter the number...");
		int r = sc.nextInt();
		int comb = getCombination(n, r);
		System.out.println(comb);
		sc.close();
	}
	
	public static int getCombination(int n, int r) {
		if(r > n) {
			System.out.println("Combination is not allowed");
			return 0;
		}
		int comb = 1;
		for(int i = 0; i < r; i++)
			comb = comb * (n - i) / (i + 1);
		return comb;
	}
}

