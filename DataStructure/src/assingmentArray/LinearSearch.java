package assingmentArray;

public class LinearSearch {
	public static void main(String[] args) {
	int [] a = {2, 5, 3, 9, 6, 11, 17, 13};
	int key = 15;
	int index = lenearSearch(a, key);
	if(index >= 0) {
		System.out.println("Element Found at index: " + index);
		} else {
		System.out.println("Element Not Found");
		}
	}
	
	public static int lenearSearch(int[] a, int key) {
		for(int i = 0; i < a.length; i++) {
			if(a[i] == key)
				return i;
		}
		return -1;
	}
}
