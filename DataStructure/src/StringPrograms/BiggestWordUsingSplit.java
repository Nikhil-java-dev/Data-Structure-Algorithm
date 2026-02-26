package StringPrograms;

import java.util.Scanner;

public class BiggestWordUsingSplit {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String...");
		String s = sc.nextLine();
		String biggest = biggestWord(s);
		System.out.println("String biggest Words is: " + biggest);
		sc.close();
	}
	
	public static String biggestWord(String s) {
		String biggest = "";
		String [] str = s.trim().split("\s+");
		for(String s1 : str) {
			if(s1.length() > biggest.length())
				biggest = s1;
		}
		return biggest;
	}
}
