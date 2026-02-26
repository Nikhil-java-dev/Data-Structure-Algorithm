package practiceArray;

public class ShiftingZeroToEnd {
	public static void main(String[] args) {
		int a[] = {0, 1, 0, 3, 12};
		int[] ar = shiftZeroAtEnd(a);
		for(int x : ar)
			System.out.println(x);
	}
	
	public static int[] shiftZeroAtEnd(int [] a) {
		if(a == null || a.length < 2)
			return a;
//		int nonZeroCount = 0;
//		for(int x : a) {
//			if(x != 0) {
//				nonZeroCount++;
//			}
//		}
		int index = 0;
		for(int i = 0; i < a.length; i++) {
			if(a[i] != 0)
				a[index++] = a[i];
		}
//		for(int i = nonZeroCount; i < a.length; i++)
//			a[i] = 0;
//			return a;
		
		while (index < a.length) {
	        a[index++] = 0;
	    }
	    return a;
	}
}
