package assingmentArray;

import java.util.Scanner;

public class Q12 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your array size: ");
		int size = sc.nextInt();
		int [] a = new int[size];
		for(int i = 0; i < a.length; i++) {
			System.out.println("Enter your Array elements: " + i);
			a[i] = sc.nextInt();
		}
		
		int sum = consecutiveMaximum(a);
			System.out.println("finalCount is: " + sum);
		sc.close();
	}
	
	public static int consecutiveMaximum(int[] a) {
		int tempCount = 0;
		int finalCount = 0;
		for(int i = 0; i < a.length; i++) {
			if(a[i] == 1) {
				tempCount++;
				if(tempCount > finalCount) {
					finalCount = tempCount;
				}

			} else {
			tempCount = 0;
		}
			
		}
		return finalCount;
}
}

