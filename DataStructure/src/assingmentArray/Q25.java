package assingmentArray;

public class Q25 {
	public static void main(String[] args) {
		int [] a = {10, 20, 30, 40, 50, 60, 70};
		rotateLeft(a);
	}
	
	public static void rotateLeft(int[] a) {
		int temp = a[0];
		for(int i = 1; i < a.length; i++) {
			a[i - 1] = a[i];
		}
		a[a.length - 1] = temp;
		for(int x : a) {
			System.out.print(x + " ");
		}
	}
}
