package StringPrograms;

import java.util.Scanner;

public class RemoveDuplicate {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String...");
		String s1 = sc.nextLine();
		String s = getNonDuplicates(s1);
		System.out.println(s);
		sc.close();
	}
	
	public static String getNonDuplicates(String s) {
		s = s.toLowerCase();
		int [] freq = new int[26];
		for(int i = 0; i < s.length(); i++) {
			freq[s.charAt(i) - 97]++;
		}
		String res = "";
		for(int i = 0; i < freq.length; i++) {
			if(freq[i] == 1) {
				res = res + (char)(i + 97);
			}
		}
		return res;
	}
}
