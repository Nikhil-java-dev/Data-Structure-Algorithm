package recursion;

import java.util.Scanner;

public class Permutation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number...");
		int n = sc.nextInt();
		System.out.println("Enter the number...");
		int r = sc.nextInt();
		int perm = getPermutation(n, r);
		System.out.println(perm);
		sc.close();
	}
	
	public static int getPermutation(int n, int r) {
		if(r > n) {
			System.out.println("Permutation is not allowed");
			return 0;
		}
		int perm = 1;
		for(int i = 0; i < r; i++)
			perm = perm * (n - i);
		return perm;
	}
}
