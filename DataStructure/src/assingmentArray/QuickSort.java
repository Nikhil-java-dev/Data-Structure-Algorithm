package assingmentArray;

public class QuickSort {
	public static void main(String[] args) {
		int[] a = { 8, 4, 7, 9, 3, 6, 2, 1, 5 };
		quickSort(a, 0, a.length - 1);
		for (int num : a) {
			System.out.print(num + " ");
		}
		
	}
	
	public static void quickSort(int [] a, int low, int high) {
		if(low < high) {
			int pi = partition(a, low, high);
			quickSort(a, low, pi - 1);
			quickSort(a, pi + 1, high);
		}
	}
	
	public static int partition(int[] a, int low, int high) {
		int i = low - 1;
		for(int j = low; j < high; j++) {
			if(a[j] < a[high]) {
				i++;
				swap(a, i, j);
			}
		}
			swap(a,i + 1, high);
			return i + 1;
	}
	
	public static void swap(int [] a, int i, int j) {
		int temp = a[i];
		a[i] = a[j];
		a[j] = temp;
	}
}
