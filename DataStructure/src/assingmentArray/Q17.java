package assingmentArray;
/*
WAJP to reverse 1st half and 2nd half elements
of array.

Original array:10 20 30 40 50 60 70
Reversed array:40 30 20 10 70 60 50

 */
public class Q17 {
	public static void main(String[] args) {
		int [] a = {10, 20, 30, 40, 50, 60, 70};
		int i = 0;
		int length = a.length / 2;
		int j = a.length - 1;
		getReverseTwoHalfArray(a, i, length);
		getReverseTwoHalfArray(a, length, j);
		for(int x : a) {
			System.out.println("after swap: " + x);
		}
	}
	 
	public static int[] getReverseTwoHalfArray(int[] a, int i, int j) {
		//j = a.length / 2 - 1;
		while(i < j) {
			Q15.getSwap(a, i++, j--);
		}
		return a;
	}
}
