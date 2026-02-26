package StringPrograms;

public class MinFrequencyOfLowest {
	public static void main(String[] args) {
		String s = "sssfgfggfbsaayq";
		char c = maxFrequency(s);
		System.out.println(c);
		
	}
	
	public static char maxFrequency(String s) {
		s = s.toLowerCase();
		int [] freq = new int[26];
		for(int i = 0; i < s.length(); i++) {
			freq[s.charAt(i) - 97]++;
		}
		char min = s.charAt(0);
		int minFreq = Integer.MAX_VALUE;
		for(int i = 0; i < freq.length; i++) {
			if(freq[i] > 0 && freq[i] < minFreq) {
				minFreq = freq[i];
				min = (char)(i + 97);
				System.out.println(minFreq);
			}
		}
		return min;
	}
		
}
