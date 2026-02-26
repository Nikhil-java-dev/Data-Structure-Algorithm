package StringPrograms;

public class OneStringIsSubstringOfAnotherString {
	public static void main(String[] args) {
		String s1 = "abcdef";
		String s2 = "abc";
		
		boolean s = isSubstring(s1, s2);
		System.out.println(s);
		
	}
	
	public static boolean isSubstring(String s1, String s2) {
		if(s2.length() > s1.length())
			return false;
		int l1 = s1.length(); 
		int l2 = s2.length();
		for(int i = 0; i <= l1 - l2; i++) {
			int j = 0;
			while(j < l2 && s2.charAt(j) == s1.charAt(i + j)) {
				j++;
			}
			if(j == l2)
				return true;
		}
		return false;
			
	}
}
