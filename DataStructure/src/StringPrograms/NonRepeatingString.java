package StringPrograms;

import java.util.Scanner;

public class NonRepeatingString {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String...");
		String s1 = sc.nextLine();
		int freq = frequency(s1);
		System.out.println(freq);
		sc.close();
	}
	
	public static int frequency(String s) {
		s = s.toLowerCase();
		int [] freq = new int[26];
		for(int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if(c >= 65 && c <= 90)
				freq[c - 65]++;
			else if(c >= 97 && c <= 122)
				freq[c - 97]++;
		}
		
		for(int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if(freq[c - 97] == 1)
				return i;
		}
		return -1;		
	}
}