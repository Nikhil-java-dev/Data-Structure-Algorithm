package StringPrograms;

public class SortingWord {
	public static void main(String[] args) {
		String s1 = "dfeddbdacydb";
		String s = sort(s1);
		System.out.println(s);
	}
	
	public static String sort(String s) {
		int freq[] = new int[26];
		for(int i = 0; i < s.length(); i++) {
			freq[s.charAt(i) - 97]++;
		}
		String res = "";
		for(int i = 0; i <freq.length; i++) {
			while(freq[i]-- > 0)
				res = res + (char)(i + 97);
		}
		return res;
	}
}
