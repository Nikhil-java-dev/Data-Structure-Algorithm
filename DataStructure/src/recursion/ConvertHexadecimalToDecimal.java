package recursion;

import java.util.Scanner;

public class ConvertHexadecimalToDecimal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number...");
		String s = sc.nextLine();
		String hexa = convertHexaToDecimal(s);
		System.out.println(hexa);
		sc.close();
	}
	
	public static String convertHexaToDecimal(String s) {
		int dec = 0;
		int sixteenMultiple = 1;
		
		for(int i = s.length()-1; i >= 0; i--) {
			char c = s.charAt(i);
			System.out.println("c is: " + c);
			if(c >= '0' && c <= '9')
				dec = dec + sixteenMultiple * (c - 48);
			else if(c >= 65 && c <= 70)
				dec = dec + sixteenMultiple * (c - 55);
			else if(c >= 'a' && c <= 'f')
				dec = dec + sixteenMultiple * (c - 87);
			else
				System.out.println("invalid! number should be in range 0 to F");
			sixteenMultiple *= 16;
		}
		return "decimal of " + s + "is: " + dec;
	}
}