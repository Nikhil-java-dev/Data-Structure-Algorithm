package practiceArray;

import java.util.Scanner;

public class RotateArrayRight {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			System.out.println("enter the size");
			int size = sc.nextInt();
			int [] a = new int[size];
			for(int i = 0; i < a.length; i++) {
				System.out.println("Enter the elements at: " + (i + 1));
				a[i] = sc.nextInt();
			}
			int[] arr = rotate(a); 
			for(int x : arr) {
				System.out.print(x + " ");
			}
			sc.close();
	}
	
	public static int[] rotate(int[] a) {
		if(a == null || a.length == 0)
			return a;
		int temp = a[a.length - 1];
		for(int i = a.length - 2; i >= 0; i--) {
			a[i + 1] = a[i];
		}
		a[0] = temp;
		return a;
	}
	
}
