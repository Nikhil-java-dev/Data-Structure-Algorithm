package practiceArray;

public class MovingAllNegativeNumberOneSide {
	public static void main(String[] args) {
		try {
			int a[] = {1, -2, 3, -4, 5};
			int[] ar = moveNeg(a);
			for(int x : ar)
				System.out.print(x + " ");
		} catch(NoElementFoundInArrayException e) {
			System.out.println(e.getMessage());
		}
	}
	public static int[] moveNeg(int[] a) throws NoElementFoundInArrayException {
		if(a == null || a.length == 0) {
			throw new NoElementFoundInArrayException("Array Is Empty OR NULL!!!");
		}
			int start = 0;
			int end = a.length - 1;
			while(start < end) {
				if(a[start] < 0 && a[end] >= 0) {
					int temp = a[start];
					a[start] = a[end];
					a[end] = temp;
				}
				if(a[start] >= 0) start++;
				if(a[end] < 0) end--;
			}
			return a;
	}
	
}
