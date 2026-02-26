package assingmentArray;
/*
Q:10

WAJP for below requirements:
Original array:2 5 4 3 6
resultant array:360 144 180 240 120

 */
public class Q10 {
	public static void main(String[] args) {
		int [] a = {2, 5, 4, 3, 6};
		int[]  res = getProdOfDivideBySelf(a);
		System.out.println("===============");
		for(int x : res)
			System.out.println("Result is: " + x);
	}
	public static int[] getProdOfDivideBySelf(int [] a) {
		int [] res = new int[a.length];
		int product = 1;
		for(int i = 0; i < a.length; i++) {
			product = product * a[i];
			System.out.println("Product is: " + product);
		}
		for(int j = 0; j < a.length; j++)
			res[j] = product / a[j];
		return res;
	}
}