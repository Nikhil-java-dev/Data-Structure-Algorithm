package StringPrograms;

import java.util.Scanner;

public class FrequencyOfString {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String...");
		String s1 = sc.nextLine();
		frequency(s1);
		sc.close();
	}
	
	public static void frequency(String s) {
		int [] freq = new int[26];
		for(int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if(c >= 65 && c <= 90)
				freq[c - 65]++;
			else if(c >= 97 && c <= 122)
				freq[c - 97]++;
		}
		
		for(int i = 0; i < freq.length; i++) {
			if(freq[i] > 0)
				System.out.println((char)(i + 97) + " is: " + freq[i] + "times");
		}
			
	}
}
