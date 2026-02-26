package practiceArray;

import java.util.Scanner;

public class SelectionSort {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of array: ");
		int size = sc.nextInt();
		int [] a = new int[size];
		for(int i = 0; i < a.length; i++) {
			System.out.print("Enter the number " + i + " is: " );
			a[i] = sc.nextInt();
		}
		
		System.out.print("Array before Sorting: ");
		for(int x : a) {
			System.out.print(x + " ");
		}
		
		selectionSort(a);
		
		System.out.print("\nArray After Sorting: ");
		for(int x : a) {
			System.out.print(x + " ");
		}
		sc.close();
	}
	
	public static void selectionSort(int [] a) {
		int n = a.length;
		for(int i = 0; i < a.length; i++) {
			int min = a[i];
			int minIndex = i;
			for(int j = i + 1; j < n; j++) {
				if(a[j] < a[i]) {
					min = a[j];
					minIndex = j;
				}
			}
			a[minIndex] = a[i];
			a[i] = min;
		}
	}
}
