package assingmentArray;
/*
WAJP to swap two index values of the array.

Original array: 10 20 30 40 50 60 70

Swapped array:	10 60 30 40 50 20 70

 */
public class Q15 {
	public static void main(String[] args) {
		int [] a = {10, 20, 30, 40, 50, 60, 70};
		int i = 1;
		int j = 5;
		int[] arr = getSwap(a, i, j);
		for(int x : arr) {
			System.out.println("after swap: " + x);
		}
	}
	 
	public static int[] getSwap(int[] a, int i, int j) {
		int temp = a[i];
		a[i] = a[j];
		a[j] = temp;
		return a;
	}
}
