package practiceArray;

public class CheckedAscendingOrder {
	public static void main(String[] args) {
		int a[] = {2,4,1,7};
		boolean isSorted = isSorted(a);
		if(isSorted) {
			System.out.println("Array is sorted");
		} else {
			System.out.println("Array Not sorted");
		}
			
	}
	
	public static boolean isSorted(int[] a) {
		if(a == null || a.length < 2) {
			return true;
		}
		for(int i = 0; i < a.length - 1; i++) {
			if(a[i] > a[i + 1])
				return false;
		}
		return true;
	}
}
