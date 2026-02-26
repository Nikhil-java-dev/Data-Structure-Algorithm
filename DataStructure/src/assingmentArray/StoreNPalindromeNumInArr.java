package assingmentArray;

public class StoreNPalindromeNumInArr {
	public static void main(String[] args) {
		int n = 15;
		int[] palin = getNPalindrome(n);
		for(int x : palin) {
			System.out.print(x + " ");
		}
		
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
	
	public static int[] getNPalindrome(int n) {
		int[] palin = new int[n]; 
		int index = 0;
		for(int i = 0; ; i++) {
			if(isPalindrome(i)) {
				palin[index++] = i;
			}
			if(index >= n)
				return palin;
		}
	}
}
