package StringPrograms;

public class Pangram {
	public static void main(String[] args) {
		String s1 = "The quick brown fox jumps over the lazy dog";
		boolean s = isPangram(s1);
		if(s) {
			System.out.println("String is Pangram " + s);
		} else {
			System.out.println("String is not Pangram " +s);
		}
	}
	
	public static boolean isPangram(String s1) {
		int freq[] = getFreq(s1.trim());
		for(int i = 0; i < 26; i++) {
			if(freq[i] == 0)
				return false;
		}
		return true;
	}
	
	public static int[] getFreq(String s) {
		s = s.trim().toLowerCase();
		int [] freq = new int[26];
		for(int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if(c >= 97 && c <= 122)
			freq[c - 97]++;
		}
		return freq;
	}
}
