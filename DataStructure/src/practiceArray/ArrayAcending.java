package practiceArray;

import java.util.Scanner;

public class ArrayAcending {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of array: ");
		int size = sc.nextInt();
		int[] a = new int[size];
		for (int i = 0; i < a.length; i++) {
			System.out.print("Enter the number " + i + " is: ");
			a[i] = sc.nextInt();
		}
		boolean b = isAcending(a);
		if (b) {
			System.out.println("Array in accending order...");
		} else {
			System.out.println("Array in Not in accending order...");
		}
		sc.close();
	}

	public static boolean isAcending(int[] a) {
		int n = a.length;
		for (int i = 0; i < n - 1; i++) {
			for (int j = i + 1; j < n; j++) {
				if (a[i] > a[j]) {
					return false;
				}
			}
		}
		return true;
	}
}
