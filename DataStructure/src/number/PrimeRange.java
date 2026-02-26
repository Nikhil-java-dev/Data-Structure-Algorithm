package number;

import java.util.Scanner;

public class PrimeRange {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range...");
		int range = sc.nextInt();
		int count = 0;
		for(int i = 1; i <= range; i++) {
			if(isPrime(i)) {
				System.out.print(i + "  ");
				count++;
			}
		}
		System.out.println("\nTotal such Happy number is: " + count);
		sc.close();
	}
	
	public static boolean isPrime(int n) {
		if(n < 2)
			return false;
		else if(n == 2 || n == 3)
			return true;
		else if(n % 2 == 0)
			return false;
		for(int i = 3; i * i <= n; i += 2) {
			if(n % i == 0)
				return false;
		}
		return true;
	}
}
