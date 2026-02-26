package assingmentArray;

public class Q23 {
	public static void main(String[] args) {
		int [] a = {10, 20, 30, 40, 50, 60, 70};
		int k = 2;
		rotateRight(a, k);
	}
	
	public static void rotateRight(int[] a, int k) {
		k = k % a.length;
		Q16.getReverseArray(a, 0, a.length - 1);
		Q16.getReverseArray(a, 0, k - 1);
		Q16.getReverseArray(a, k, a.length - 1);
		for(int x : a) {
			System.out.print(x + " ");
		}
	}
}
