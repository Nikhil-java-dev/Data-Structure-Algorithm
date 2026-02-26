package assingmentArray;
/*
 * product-of-array-except-self
 * https://leetcode.com/problems/product-of-array-except-self/
 */
public class Q11 {
	public static void main(String[] args) {
		int [] a = {2, 0, 0, 3, 6};
		int[]  res = productExceptSelf(a);
		System.out.println("===============");
		for(int x : res)
			System.out.println("Result is: " + x);
	}
	
	public static int[] productExceptSelf(int[] a) {
		int [] res = new int[a.length];
		int product = 1;        int countZero = 0;
		for(int i = 0; i < a.length; i++) {
			if(a[i] == 0)
				 countZero++;
			else	
				product = product * a[i];
		}
		
		if(countZero > 1) {
			return res;
		}
			System.out.println("Product is: " + product);
		for(int i = 0; i < a.length; i++) {
			if(countZero == 0)
				res[i] = product / a[i];
			else
				res[i] = (a[i] != 0 ? 0 : product);
		}
		return res;
	}
}