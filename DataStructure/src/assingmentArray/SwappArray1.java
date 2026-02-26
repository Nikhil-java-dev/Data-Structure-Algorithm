package assingmentArray;

public class SwappArray1 {
	public static void main(String[] args) {
		int [] a = {10, 20, 30, 50, 45,};
		int [] b = {2, 4, 6, 8, 10};
		System.out.println("Before Swapping...");
		printDisplay(a);
		printDisplay(b);
		printSwap(a, b); 
		System.out.println("After Swapping...");
		printDisplay(a);
		printDisplay(b);
	}
	
	public static void printSwap(int [] a, int [] b) {
		int [] temp = a;
		a = b;
		b = temp;
	}
	
	public static void printDisplay(int [] a) {
		for(int x : a) {
			System.out.print(x + " ");
		}
		System.out.println();
	}
}
