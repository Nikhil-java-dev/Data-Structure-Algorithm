package recursion;

import java.util.Scanner;

public class PowerOfThree {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st numbeer...");
		int n = sc.nextInt();
		boolean isPowOfTwo = isPowOfThree(n);
		if(isPowOfTwo) {
			System.out.println(isPowOfTwo + "! "+ n + " Is Power of two ");
		} else {
			System.out.println(isPowOfTwo + "! "+ n + " Is Not Power of two ");
		}
		sc.close();
	}
	
	public static boolean isPowOfThree(int n) {
		if(n == 1)
			return true;
		if(n % 3 != 0)
			return false;
		return isPowOfThree(n / 3);
	}

}
