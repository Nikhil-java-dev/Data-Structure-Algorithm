package assingmentArray;

public class CountPalindromeFromArr {
	public static void main(String[] args) {
		int [] a = {10, 1, 3, 110, 151, 220, 202, 197, 121, 111, 231};
		PrintPalindrome(a);
	}
	
	public static void PrintPalindrome(int[] a) {
		int count = 0;
		for(int x : a) {
			if(isPalindrome(x)) {
				System.out.print(x + " ");
				count++;	
			}	
		}
		System.out.println("\nTotal count of Palindrom from Array is: " + count);
	}
	
	public static boolean isPalindrome(int n) {
		int rev = reverse(n);
		if(n != rev)
			return false;
		return true;	
	}
	
	public static int reverse(int n) {
		int rev = 0;
		while(n > 0) {
			int rem = n % 10;
			rev = rev * 10 + rem;
			n /= 10;
		}
		return rev;
	}
}
