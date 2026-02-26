package practiceArray;

public class SwapArray {
	public static void main(String[] args) {
		int a[] = {2, 4, 5, 7, 9};
		int b[] = {9, 7, 5, 4, 2};
		
		System.out.print("Array a before swaping...");
		printArray(a);
		
		System.out.print("Array b before swaping...");
		printArray(b);
		
		
		int[] temp = a;
		a = b;
		b = temp;
		
		System.out.print("Array  a After  swaping...");
		printArray(a);
		
		System.out.print("Array  b After  swaping...");
		printArray(b);
	}
	
	public static void printArray(int[] a) {
		for(int x : a) {
			System.out.print(x + " ");
		}
		System.out.println();
	}
	public static void swap(int [] a, int[] b) {
		int[] temp = a;
		a = b;
		b = temp;
	}
}
