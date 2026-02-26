package recursion;

import java.util.Scanner;

public class Ugly {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the numbeer...");
		int n = sc.nextInt();
		boolean isUgly = isUgly(n);
		if(isUgly) {
			System.out.println(isUgly + "! "+ n + " Is Ugly number ");
		} else {
			System.out.println(isUgly + "! "+ n + " Is Not Ugly number");
		}
		sc.close();
	}
	
	public static boolean isUgly(int n) {
		if(n <= 0) return false;
		if(n == 1) return true;
		else if(n % 2 == 0) return isUgly(n / 2); 
		else if(n % 3 == 0) return isUgly(n / 3); 
		else if(n % 5 == 0) return isUgly(n / 5); 
		else return false;
	}
}