package assingmentArray;

import java.util.Arrays;
import java.util.Scanner;

public class SieveOfEratosthenes {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number is: ");
		int n = sc.nextInt();
		int prime = countPrimFromRange(n);
		System.out.println(prime);
		sc.close();
	}
	
	public static int countPrimFromRange(int n) {
		boolean[] prime = new boolean[n];
		if(n < 2)
			return 0;
		Arrays.fill(prime, true);
		prime[0] = false;
		prime[1] = false;
		for(int i = 2; i*i <= n; i++) {
			if(prime[i]) {
				for(int j = i * i; j < n; j += i) {
					prime[j] = false;
				}
			}
		}
		int count = 0;
		for(int i = 2; i <prime.length; i++) {
			if(prime[i])
				count++;
		}
		System.out.print("Total count of prime number is: ");
		return count;
		
	}
}
