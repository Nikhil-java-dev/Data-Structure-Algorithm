package number;

import java.util.Scanner;

public class RangePalindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range...");
		int range = sc.nextInt();
		int count = 0;
		for(int i = 1; i <= range ; i++) {
			if(isPalindrome(i)) {
				if(count % 2 == 1)
				System.out.print(i + "  ");
				count++;
			}
		}
		System.out.println("\nTotal such Palindrome number is: " + count);
		sc.close();
	}
	
	public static boolean isPalindrome(int n) {
		int rev = getReverse(n);
		if(rev != n)
			return false;
		return true;
	}
	
	public static int getReverse(int n) {
		int rev = 0;
		while(n > 0) {
			int rem = n % 10;
			rev = rev * 10 + rem;
			n /= 10;
		}
		return rev;
	}
}
