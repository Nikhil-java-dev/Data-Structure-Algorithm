package recursion;

import java.util.Scanner;

public class HCF {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st numbeer...");
		int a = sc.nextInt();
		System.out.println("Enter 2nd numbeer...");
		int b = sc.nextInt();
		int hcf = getHcf(a, b);
		System.out.println("Hcf of " + a + ", " + b + " is: " + hcf);
		sc.close();
	}
	
	public static int getHcf(int a, int b) {
		if(b == 0)
			return a;
		return getHcf(b, a % b);
	}

}
