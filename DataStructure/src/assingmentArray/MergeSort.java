package assingmentArray;

public class MergeSort {
	public static void main(String[] args) {
		int[] a = { 30, 18, 20, 15, 5 };
		System.out.print("Before Sorting Array is: ");
		for (int x : a) {
			System.out.print(x + " ");
		}
		mergeSort(a, 0, a.length - 1);
		System.out.print("\nAfter Sorting Array is: ");
		for (int x : a) {
			System.out.print(x + " ");
		}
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
		int indx1 = start;
		int indx2 = mid + 1;
		int indx3 = 0;
		while (indx1 <= mid && indx2 <= end) {
			if (a[indx1] < a[indx2]) {
				merged[indx3++] = a[indx1++];
			} else {
				merged[indx3++] = a[indx2++];
			}
		}
		while (indx1 <= mid)
			merged[indx3++] = a[indx1++];
		while (indx2 <= end)
			merged[indx3++] = a[indx2++];

		for (int i = start, j = 0; i <= end; i++, j++) {
			a[i] = merged[j];
		}
	}
}
