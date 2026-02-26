package number;

import java.util.Scanner;

public class NthPrime {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the range...");
//		int range = sc.nextInt();
		System.out.println("Enter the Kth position you want...");
		int k = sc.nextInt();
		int count = 0;
		for(int i = 1; ; i++) {
			if(isPrime(i)) {
				count++;
				if(k == count) {
					System.out.print(k + "th Prime number is: " + i);
					sc.close();
					return;
				}
			}
		}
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
