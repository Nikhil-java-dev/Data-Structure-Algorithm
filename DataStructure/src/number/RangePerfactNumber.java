package number;

import java.util.Scanner;

public class RangePerfactNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range...");
		int range = sc.nextInt();
		int count = 0;
		for(int i = 1; i <= range ; i++) {
			if(isPerfact(i)) {
				System.out.print(i + "  ");
				count++;
			}
		}
		System.out.println("\nTotal such Palindrome number is: " + count);
		sc.close();
	}
	
	public static boolean isPerfact(int n) {
		if(n == 1)
			return false;
		int sum = 1;
		int i = 2;
		while(i * i <= n) {
			if(n % i == 0) {
				int fact1 = i;
				int fact2 = n / i;
				if(fact1 == fact2)
					sum = sum + fact1;
				else
					sum = sum + (fact1 + fact2);
			}
			i++;
		}
		if(n != sum)
			return false;
		return true;
	}
}
