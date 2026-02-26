package StringPrograms;

import java.util.Scanner;

public class PrintFrequency {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your String: ");
		String s = sc.nextLine();
		printFrequency(s);
		sc.close();

	}

	public static void printFrequency(String s) {
		int[] freq = new int[256];
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			freq[c]++;
		}

		for (int i = 0; i < freq.length; i++) {
			if (freq[i] > 0)
				System.out.println((char) (i) + "is: " + freq[i] + "times");

		}
	}
}
