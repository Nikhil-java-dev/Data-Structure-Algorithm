package practiceArray;

public class MovingAllNegativeNumberOneSide2 {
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
			int[] temp = new int[a.length];
		int index = 0;
		for(int x : a) {
			if(x >= 0)
			temp[index++] = x;
		}
		
		for(int x : a)
			if(x < 0)
				temp[index++] = x;
		return temp;
	}
}
