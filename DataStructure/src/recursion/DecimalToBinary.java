package recursion;

import java.util.Scanner;

public class DecimalToBinary {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the numbeer...");
		int n = sc.nextInt();
		String convertDecimalToBinary = convertDecimalToBinary(n);
		System.out.println(" your binary is: " + convertDecimalToBinary);
		sc.close();
}

	public static String convertDecimalToBinary(int n) {
		if(n == 0) return "0";
		if(n < 0) return "-" + convertDecimalToBinary(-n) ;
		if(n == 1) return "1";
		return convertDecimalToBinary(n / 2) + (n % 2);
	}
}
