package assingmentArray;

public class Q35TwoArrSameVal {
	public static void main(String[] args) {
		int [] a = {0, 1, 1, 0, 2, 0, 0, 1, 2, 1, 0};
		int [] b = {0, 1, 1, 0, 2, 0, 0, 1, 2, 1, 0};
		boolean isSameVal = isSameVal(a, b);
		if(isSameVal) {
			System.out.println("same");
		} else { 
			System.out.println("not same");
		}
	}
	
	public static boolean isSameVal(int[]a, int []b) {
		if(a.length != b.length)
			return false;
		for(int i = 0; i < a.length; i++) {
			if(a[i] != b[i])
				return false;
		}
		return true;
	}
}
