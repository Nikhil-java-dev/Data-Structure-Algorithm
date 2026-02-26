package assingmentArray;

public class Q27 {
	public static void main(String[] args) {
		int [] a = {7, 4, 3, 0, 5, 1, 6};
		int m = missingNumber(a);
			System.out.println(m + " is missing number");
	}
	
	public static int missingNumber(int[] a) {
        int sum = 0;
        for(int x : a){
            sum += x;
        }
        int n = a.length;
        return n * (n + 1) / 2 - sum;
    }
}