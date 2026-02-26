package number;

import java.util.Scanner;

public class Dissarium {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range...");
		int range = sc.nextInt();
		int count = 0;
		for(int i = 1; i <= range; i++) {
			if(isDissarium(i)) {
				System.out.print(i + "  ");
				count++;
			}
		}
		System.out.println("\nTotal such Dissarium number is: " + count);
		sc.close();
	}
	
	public static boolean isDissarium(int n) {
		int count = getCount(n);
		int original = n;
		int sum = 0;
		while(n > 0) {
			sum = sum + getPow(n % 10, count--);
			n /= 10;
		}
		return sum == original;
	}
	
	public static int getCount(int n) {
		int count = 0;
		while(n > 0) {
			count++;
			n /= 10;
		}
		return count;
	}
	
	public static int getPow(int a, int b) {
		int pow = 1;
		for(int i = 1; i <= b; i++) {
			pow = pow * a;
		}
		return pow;
	}
}
