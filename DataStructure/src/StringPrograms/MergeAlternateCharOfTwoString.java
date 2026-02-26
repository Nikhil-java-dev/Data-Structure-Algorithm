package StringPrograms;

import java.util.Scanner;

public class MergeAlternateCharOfTwoString {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String...");
		String s1 = sc.nextLine();
		System.out.println("Enter String...");
		String s2 = sc.nextLine();
		String mergeAltCharOfTwoString = mergeAltCharOfTwoString(s1, s2);
		System.out.println(" Merged String  is: " + mergeAltCharOfTwoString);
		sc.close();
	}
	
	public static String mergeAltCharOfTwoString(String s1, String s2) {
		String res = "";
		int i = 0;
		while(i < s1.length() && i < s2.length()) {
			res = res + s1.charAt(i) + s2.charAt(i);
			i++;
		}
		return i < s1.length() ? res + s1.substring(i) : res + s2.substring(i);
	}
}
