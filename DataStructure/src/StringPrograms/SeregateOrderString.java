package StringPrograms;

import java.util.Scanner;

public class SeregateOrderString {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String...");
		String s = sc.nextLine();
		String seregateString = seregateString(s);
		System.out.println(" seregate String  is: " + seregateString);
		sc.close();
	}
	
	public static String seregateString(String s) {
		String alp = "";
		String num = "";
		for(int i = 0; i < s.length(); i++ ) {
			char c = s.charAt(i);
			if(c >= 48 && c <= 57)
				num = num + c;
			else
				alp = c + alp;
		}
		return alp + num;
	}
}