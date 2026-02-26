package assingmentArray;

import java.util.Scanner;

/*
WAJP to check array is a palindromic array or
not. Return true or false accordingly.
Original array:10 20 30 40 30 20 10
Output: true
Original array:10 20 30 40 30 50 10
Output: false
 */
public class Q18 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your size: " );
		int size = sc.nextInt();
		int [] a = new int [size];
		System.out.println("Enter array element: ");
		for(int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
		for(int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
		System.out.println();
		boolean isPalindromic = isPalindromic(a);
		if(isPalindromic) {
			System.out.println("Array is Palindromic...");
		} else {
			System.out.println("Array is not Palindromic...");
		}
		sc.close();
	} 
	
	public static boolean isPalindromic(int [] a) {
		int start = 0;        int end = a.length - 1;
		while(start < end) {
			if(a[start] != a[end]) {
				return false;
			}
			start++;      end--;
		}
		return true;
	}
}
 