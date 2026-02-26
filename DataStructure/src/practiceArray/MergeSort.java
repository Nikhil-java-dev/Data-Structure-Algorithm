package practiceArray;

import java.util.Scanner;

public class MergeSort {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of Array...");
		int size = sc.nextInt();
		int[] a = new int[size];
		for (int i = 0; i < a.length; i++) {
			System.out.print("Enter the Element at index " + i + ": ");
			a[i] = sc.nextInt();
		}
		System.out.println("Before Sorting Array is...");
		for (int x : a) {
			System.out.print(x + " ");
		}

		mergeSort(a, 0, a.length - 1);

		System.out.println("After Sorting Array is...");
		for (int x : a) {
			System.out.print(x + " ");
		}
		sc.close();
	}

	public static void mergeSort(int[] a, int start, int end) {
		int mid = start + (end - start) / 2;
		if (start < end) {
			mergeSort(a, start, mid);
			mergeSort(a, mid + 1, end);
			merge(a, start, mid, end);
		}
	}

	public static void merge(int[] a, int start, int mid, int end) {
		int merged[] = new int[end - start + 1];
		int indx1 = start, indx2 = mid + 1, indx3 = 0;
		while (indx1 <= mid && indx2 <= end) {
			if (a[indx1] < a[indx2])
				merged[indx3++] = a[indx1++];
			else
				merged[indx3++] = a[indx2++];
		}

		while (indx1 <= mid)
			merged[indx3++] = a[indx1++];
		while (indx2 <= end)
			merged[indx3++] = a[indx2++];

		for (int i = start, j = 0; i <= end; i++, j++)
			a[i] = merged[j];

	}

}
