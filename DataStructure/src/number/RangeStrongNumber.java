package number;

import java.util.Scanner;

public class RangeStrongNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range...");
		int range = sc.nextInt();
		int count = 0;
		for(int i = 1; i <= range ; i++) {
			if(isStrong(i)) {
				System.out.print(i + "  ");
				count++;
			}
		}
		System.out.println("\nTotal such Strong number is: " + count);
		sc.close();
	}
	
	public static boolean isStrong(int n) {
		int orignal = n;
		int temp = 0;
		while(n > 0) {
			int rem = n % 10;
			n /= 10;
			int i = 1;
			int fact = 1;
			while(i <= rem) {
				fact = fact * i;
				i++;
			}
//			System.out.println(" factorial of " + rem + " is: " + fact);
        	temp = temp + fact;
		}
		if(orignal != temp)
			return false;
		return true;
	}
}
