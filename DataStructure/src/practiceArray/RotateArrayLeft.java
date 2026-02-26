package practiceArray;

import java.util.Scanner;

public class RotateArrayLeft {
	public static void main(String[] args) {
		try(
		Scanner sc = new Scanner(System.in);){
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
		} catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public static int[] rotate(int[] a) {
		int temp = a[0];
		for(int i = 1; i < a.length; i++) {
			a[i - 1] = a[i];
		}
		a[a.length - 1] = temp;
		return a;
	}
}
