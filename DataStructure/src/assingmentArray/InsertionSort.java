package assingmentArray;

public class InsertionSort {
	public static void main(String[] args) {
		int [] a = {30, 18, 20, 15, 5};
		System.out.print("Before Sorting Array is: " );
		for(int x : a) {
			System.out.print(x + " ");
		}
		insertionSort(a);
		System.out.print("\nAfter Sorting Array is: " );
		for(int x : a) {
			System.out.print(x + " ");
		}
	}
	public static void insertionSort(int[] a) {
		int n = a.length;
		for(int i = 1; i < n; i++) {
			int key = a[i];
			int j = i - 1;
			while(j >= 0 && a[j] >= key) {
				a[j + 1] = a[j];
				j--;
			}
			a[j + 1] = key;
		}
	}
}
