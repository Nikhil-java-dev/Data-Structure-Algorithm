package assingmentArray;

public class SelectionSort {
	public static void main(String[] args) {
		int [] a = {12, 6, 3, 7, 2, 13, 15};
		System.out.print("Array before Sorting: ");
		for(int x : a) {
			System.out.print(x + " ");
		}
		
		selectionSort(a);
		
		System.out.print("\nArray After Sorting: ");
		for(int x : a) {
			System.out.print(x + " ");
		}
	}
	
	public static void selectionSort(int [] a) {
		int n = a.length;
		for(int i = 0; i < n - 1; i++) {
			int min = a[i];
			int minIndex = i;
			for(int j = i + 1; j < n; j++) {
				if(a[j] < min) {
					min = a[j];
					minIndex = j;
				}
			}
			a[minIndex] = a[i];
			a[i] = min;
		}
	}
	
}
