package recursion;

import java.util.Scanner;

public class ConvertDecimalToHexaDecimal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number...");
		int n = sc.nextInt();
		String hexa = convertDecimalToHexa(n);
		System.out.println("your number's " + n + " hexa is: " + hexa);
		sc.close();
	}
	
	public static String convertDecimalToHexa(int n) {
		String hexa = "";
		while(n > 0) {
			int rem = n % 16;
			if(rem < 10)
				hexa = rem + hexa;
			else
				hexa = (char)(55 + rem) + hexa;
			n /= 16;
		}
		return hexa;
	}

}
