package practiceArray;

import java.util.Scanner;

public class InsertionSort {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of an array...");
		int size = sc.nextInt();
		int a[] = new int[size];
		for(int i = 0; i < a.length; i++) {
			System.out.println("Enter the element at Index " + i + ": ");
			a[i] = sc.nextInt();
		}
		System.out.print("Array before Sorting: ");
		for(int x : a) {
			System.out.print(x + " ");
		}
		
		insertionsort(a);
		
		System.out.print("\nArray After Sorting: ");
		for(int x : a) {
			System.out.print(x + " ");
		}
		sc.close();
	}
	
	public static void insertionsort(int a[]) {
		for(int i = 1; i < a.length; i++) {
			int key = a[i];
			int j = i - 1;
			while(j >= 0 && a[j] > key) {
				a[j + 1] = a[j];
				j--;
			}
			a[j + 1] = key;
		}
	}
}
