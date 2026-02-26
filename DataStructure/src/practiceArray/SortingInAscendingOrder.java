package practiceArray;

public class SortingInAscendingOrder {
	public static void main(String[] args) {
		int a[] = {5, 8, 3, 2, 7, 6, 9};
		a = ascendinOrder(a);
		for(int x : a) {
			System.out.print(x + " ");
		}
		
	}
	
	public static int[] ascendinOrder(int [] a) {
		if(a == null || a.length == 0)
			throw new NullPointerException();
		for(int i = 0; i< a.length - 1; i++) {
			for(int j = i + 1; j < a.length; j++) {
				if(a[i] > a[j]) {
					int temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
		return a;
	}
}
