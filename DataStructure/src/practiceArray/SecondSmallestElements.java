package practiceArray;

import java.util.NoSuchElementException;

public class SecondSmallestElements {
	public static void main(String[] args) {
		int[] a = {7,7,7};
		try {
			int small = getSecondSmallest(a);
			System.out.println(small);
		} catch (AllElemetsAreSameException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	public static int getSecondSmallest(int[] a) throws AllElemetsAreSameException {
		if(a == null || a.length < 2) {
			throw new NoSuchElementException("second element is not exist!!");
		}
		int small = Integer.MAX_VALUE;
		int sSmall = Integer.MAX_VALUE;
		for(int x : a) {
			if(x < small) {
				sSmall = small;
				small = x;
			} else if(x < sSmall && x != small) {
				sSmall = x;
			}
			}
		if(sSmall == Integer.MAX_VALUE) {
			throw new AllElemetsAreSameException("All Elements Are Same");
			
		}
		return sSmall;
	}
}
