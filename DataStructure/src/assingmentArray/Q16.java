package assingmentArray;
/*
WAJP to reverse each element of the array.

Original array:10 20 30 40 50 60 70

Reversed array:70 60 50 40 30 20 10

 */
public class Q16 {
	public static void main(String[] args) {
		int [] a = {10, 20, 30, 40, 50, 60, 70};
		int i = 0;
		int j = a.length - 1;
		int[] arr = getReverseArray(a, i, j);
		for(int x : arr) {
			System.out.println("after swap: " + x);
		}
	}
	 
	public static int[] getReverseArray(int[] a, int i, int j) {
		while(i < j) {
			Q15.getSwap(a, i++, j--);
		}
		return a;
	}
}
