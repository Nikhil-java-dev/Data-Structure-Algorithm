package recursion;

import java.util.Scanner;

public class DecimalToBinary2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the numbeer...");
		int n = sc.nextInt();
		String convertDecimalToBinary = convertDecimalToBinary(n);
		System.out.println(" your binary is: " + convertDecimalToBinary);
		sc.close();
}

	public static String convertDecimalToBinary(int n) {
		String bin = "";
		while(n > 0) {
			bin = n % 2 + bin;
			n /= 2;		
		}
		return bin;
	}
}
