package StringPrograms;

public class Anagram {
	public static void main(String[] args) {
		String s1 = "silent";
		String s2 = "listen";
		boolean s = isAnagram(s1, s2);
		if(s) {
			System.out.println("String is Anagram " + s);
		} else {
			System.out.println("String is not Anagram " +s);
		}
	}
	
	public static boolean isAnagram(String s1, String s2) {
		int freq1[] = getFreq(s1);
		int freq2[] = getFreq(s2);
		for(int i = 0; i < 26; i++) {
			if(freq1[i] != freq2[i])
				return false;
		}
		return true;
	}
	
	public static int[] getFreq(String s) {
		s = s.toLowerCase();
		int [] freq = new int[26];
		for(int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			freq[c - 97]++;
		}
		return freq;
	}
}

