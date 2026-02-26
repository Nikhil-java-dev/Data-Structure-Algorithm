package practiceArray;

public class ReverseArray {
	public static void main(String[] args) {
		int [] a = {5, 7, 9, 8, 8, 4};
		a = reverse(a);
		for(int x : a) {
			System.out.print(x + " ");
		}
	}
	
	public static int[] reverse(int[] a) {
		int start = 0;
		int end = a.length - 1;
		while(start < end) {
			int temp = a[start];
			a[start] = a[end];
			a[end] = temp;
			start++;
			end--;
		}
		return a;
	}
}
