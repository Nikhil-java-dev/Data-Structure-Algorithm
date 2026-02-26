package StringPrograms;

import java.util.Scanner;

public class WordCount {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String...");
		String s = sc.nextLine();
		int wordCount = countWord(s);
		System.out.println("String have Words: " + wordCount);
		sc.close();
		
	}
	
	public static int countWord(String s) {
		int count = 0;
		for(int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if(i == 0 && c != ' ' || c != ' ' && s.charAt(i - 1) == ' ')
				count++;
		}
		return count;
	}
}
