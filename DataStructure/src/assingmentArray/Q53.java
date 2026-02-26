package assingmentArray;

public class Q53 {
	public static void main(String[] args) {
		int [] a = {12, 2000, 18, 15, 18, 12, 12};
		a = removeDuplicates(a);
		for(int x : a) {
			System.out.print(x + " ");
		}
	}
	
	public static int[] removeDuplicates(int [] a) {
		int n = a.length;
		for(int i = 0; i < n; i++) {
			for(int j = i + 1; j < n; j++) {
				if(a[i] == a[j]) {
					a[j] = a[n - 1];
					n--;
					j--;
				}
			}
		}
		int [] b = new int[n];
		for(int i = 0; i < b.length; i++) {
			b[i] = a[i];
		}
		return b;
	}
}
