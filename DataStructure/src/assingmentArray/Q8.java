package assingmentArray;
// Difference Of Sum And DigitSum
public class Q8 {
	public static void main(String[] args) {
		int[] a = {1, 15,3, 6};
		int diff = sumMinusDigSum(a);
		System.out.println(diff);
	}
	
	public static int sumMinusDigSum(int [] a) {
		int sum = 0;          int digSum = 0;
		for(int i = 0; i < a.length; i++) {
			sum += a[i];
			while(a[i] > 0) {
				digSum += a[i] % 10;
				a[i] /= 10;
			}
		}
		return sum - digSum > 0 ? sum - digSum : digSum - sum;		
	}
}