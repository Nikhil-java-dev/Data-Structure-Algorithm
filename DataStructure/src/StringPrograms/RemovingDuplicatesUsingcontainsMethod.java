package StringPrograms;

import java.util.Scanner;

public class RemovingDuplicatesUsingcontainsMethod {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String...");
		String s1 = sc.nextLine();
		String removeDuplicates = removeDuplicates(s1);
		System.out.println(" Removed String  is: " + removeDuplicates);
		sc.close();
	}

	public static String removeDuplicates(String s) {
		String res = "";
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (!res.contains(c + ""))
				res = res + c;
		}
		return res;
	}
}
