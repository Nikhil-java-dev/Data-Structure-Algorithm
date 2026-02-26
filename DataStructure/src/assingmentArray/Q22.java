package assingmentArray;

public class Q22 {
	public static void main(String[] args) {
		int [] a = {10, 20, 30, 40, 50, 60, 70};
		rotateRight(a);
	}
	
	public static void rotateRight(int[] a) {
		int temp = a[a.length - 1];
		for(int i = a.length - 2; i >= 0; i--) {
			a[i + 1] = a[i];
		}
		a[0] = temp;
		for(int x : a) {
			System.out.print(x + " ");
		}
	}
}
