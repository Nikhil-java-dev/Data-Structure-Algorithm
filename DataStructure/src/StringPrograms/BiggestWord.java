package StringPrograms;

import java.util.Scanner;

public class BiggestWord {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String...");
		String s = sc.nextLine();
		String biggest = biggestWord(s);
		System.out.println("String biggest Words is: " + biggest);
		sc.close();
	}
	
	public static String biggestWord(String s) {
		String temp = "";      String biggest= "";
		for(int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if(c != ' ')
				temp += c;
			if(c == ' ' || i == s.length() - 1) {
				if(temp.length() > biggest.length())
					biggest = temp;
				temp = "";
			}
		}
		return biggest;
	}

}
