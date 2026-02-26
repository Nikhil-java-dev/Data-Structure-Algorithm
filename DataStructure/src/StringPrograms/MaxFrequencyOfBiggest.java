package StringPrograms;

public class MaxFrequencyOfBiggest {
	public static void main(String[] args) {
		String s = "sssfgfggfas";
		char c = maxFrequency(s);
		System.out.println(c);
		
	}
	
	public static char maxFrequency(String s) {
		s = s.toLowerCase();
		int [] freq = new int[26];
		for(int i = 0; i < s.length(); i++) {
			freq[s.charAt(i) - 97]++;
		}
		char max = s.charAt(0);
		int maxFreq = Integer.MIN_VALUE;
		for(int i = 0; i < freq.length; i++) {
			if(freq[i] > 0 && freq[i] > maxFreq) {
				max = (char)(i + 97);
				maxFreq = freq[i];
			}
		}
		return max;
	}
		
}
