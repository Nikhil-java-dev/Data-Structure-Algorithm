package StringPrograms;

public class Palindrome {
	public static void main(String[] args) {
		String s1 = "madam";
		if(isPalindrome(s1)) {
			System.out.println("it is Palindrome");
		} else {
			System.out.println("it is not Palindrome");
		}
	}
	
	public static boolean isPalindrome(String s) {
		return s.equalsIgnoreCase(new StringBuilder(s).reverse().toString());
	}
}
