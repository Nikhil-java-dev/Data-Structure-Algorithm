package assingmentArray;

public class BinarySearchWithRecursion {
	public static void main(String[] args) {
		int[] a = { 2, 3, 5, 7, 9, 11, 13, 15};
		int key = 13;
		int index = binarySearch(a, key, 0, a.length - 1);
		if (index >= 0) {
			System.out.println("Element Found at index: " + index);
		} else {
			System.out.println("Element Not Found");
		}
	}

	public static int binarySearch(int[] a, int key, int start, int end) {
			int mid = start + (end - start) / 2;
			if(start <= end) {
				if (a[mid] == key)
					return mid;
				else if (a[mid] > key)
					return binarySearch(a, key, start, mid - 1);
				else
					return binarySearch(a, key, mid + 1, end);
			}
		return -1;
	}
}

