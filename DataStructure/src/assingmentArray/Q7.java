package assingmentArray;
//sum of 1d Array
public class Q7 {
	public static void main(String[] args) {
		int[] a = {2, 5, 4, 3, 6};
		int[] sum = oneDSumArray(a);
		for(int i = 0; i < sum.length; i++)
		System.out.println("Sum of array: " + sum[i]);
	}
	
	public static int[] oneDSumArray(int [] a) {
		for(int i = 1; i < a.length; i++) {
			a[i] = a[i] + a[i - 1];
			//System.out.println("Sum of array: " + a[i]);
		}
		return a;		
	}
}
