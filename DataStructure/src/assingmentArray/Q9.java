package assingmentArray;

public class Q9 {
	public static void main(String[] args) {
		int [] a = {1, 2, 1};
		int [] b = new int [a.length * 2];
		int [] res = getConcatenation(a, b);
		for(int x : res)
			System.out.println(x);
	}
	public static int[] getConcatenation(int [] a, int[] b) {
		for(int i = 0; i < a.length; i++) {
			b[i] = a[i];
			b[a.length + i] = a[i];
		}
		return b;
	}
}
//		int [] b = new int [a.length * 2];
//		for(int i = 0; i < a.length; i++) {
//			b[i] = a[i];
//			b[a.length + i] = a[i];
//		}
//		return b;
//	}
//}
