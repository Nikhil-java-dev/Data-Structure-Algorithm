package number;

import java.util.Scanner;

public class HappyNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range...");
		int range = sc.nextInt();
		int count = 0;
		for(int i = 1; i <= range; i++) {
			if(isHappyNum(i)) {
				System.out.print(i + "  ");
				count++;
			}
		}
		System.out.println("\nTotal such Happy number is: " + count);
		sc.close();
	}
	
	public static boolean isHappyNum(int n) {
		while(n > 9) {
		int sum = 0;
		while(n > 0) {
			int rem = n % 10;
			sum = sum + rem * rem;
			n /= 10;
		}
		n = sum;
	}
	return n == 1 || n == 7;
	}
}
