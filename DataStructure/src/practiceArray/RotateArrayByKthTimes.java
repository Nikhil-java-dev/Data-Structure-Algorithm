package practiceArray;

public class RotateArrayByKthTimes {
	public static void main(String[] args) {
		int a [] = {1, 2, 3, 4, 5};
		int k = 2;
		k = k % a.length;
		reverse(a, 0, a.length - 1);
		reverse(a, 0, k - 1);
	    reverse(a, k, a.length - 1);
	    for(int x : a) {
	    	System.out.print(x + " ");
	    }
		
		
	}
	
	public static int[] reverse(int[] a, int start, int end) {
		if(a == null || a.length < 2)
			return a;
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
