package assingmentArray;

import java.util.Scanner;

public class Q19 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your array size: ");
		int size = sc.nextInt();
		System.out.println("Enter your target...");
		int target = sc.nextInt();
		int [] a = new int[size];
		for(int i = 0; i < a.length; i++) {
			System.out.println("Enter your Array elements: " + i);
			a[i] = sc.nextInt();
		}
		
		int[] sum = twoSum(a, target);
		for(int x : sum)
			System.out.print(x + "  ");
		sc.close();
	}
	
	public static int[] twoSum(int[] a, int target) {
		for(int i = 0; i < a.length; i++) {
			for(int j = i + 1; j < a.length; j++) {
				
				if(a[i] + a[j] == target) {
					return new int[] {i, j};
				}
			}
		}
		return new int[] {};
	}
}
