package assingmentArray;

public class BinarySearch2 {
	public static void main(String[] args) {
		int[] a = { 2, 3, 5, 7, 9, 11, 13, 15 };
		int key = 12;
		int index = binarySearch(a, key, 0, a.length - 1);
		if (index >= 0) {
			System.out.println("Element Found at index: " + index);
		} else {
			int insertionIndex = -(index + 1);
			System.out.println("Element Not Found it should be at index: " + insertionIndex);
		}
	}

	public static int binarySearch(int[] a, int key, int start, int end) {
		while (start <= end) {
			int mid = start + (end - start) / 2;
			if (a[mid] == key)
				return mid;
			else if (a[mid] > key)
				end = mid - 1;
			else
				start = mid + 1;
		}
		return -(start + 1);
	}
}
