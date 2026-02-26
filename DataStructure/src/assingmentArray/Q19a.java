package assingmentArray;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q19a {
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
			Map <Integer, Integer> m1 = new HashMap<>();
			for(int i = 0; i < a.length; i++) {
				int complement = target - a[i];
				int val = m1.getOrDefault(complement, -1);
				if(val >= 0)
					return new int[] {i, val};
				m1.put(a[i], i);
			}
			return new int[] {};
		}
	}
		