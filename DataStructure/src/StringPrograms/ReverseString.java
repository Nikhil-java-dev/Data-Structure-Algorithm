package StringPrograms;

public class ReverseString {
	public static void main(String[] args) {
		String s1 = "mohan";
		System.out.println(reverseString(s1));

}

	public static String reverseString(String s) {
		String rev = "";
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			rev = c + rev;
		}
		return rev;
	}
}