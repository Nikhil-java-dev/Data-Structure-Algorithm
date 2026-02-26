package practiceArray;

import java.util.NoSuchElementException;

public class SecondBiggestElement {
	public static void main(String[] args) {
		int[] a = {1};
		int big = getSecondBiggest(a);
		System.out.println(big);
	}
	
	public static int getSecondBiggest(int[] a) {
		if(a == null || a.length < 2) {
			throw new NoSuchElementException("second element is not exist!!");
		}
		int max = Integer.MIN_VALUE;
		int sMax = Integer.MIN_VALUE;
		for(int x : a) {
			if(x > max) {
				sMax = max;
				max = x;
			} else if(x > sMax && x != max) {
				sMax = x;
			}
		}
		return sMax;
	}
}
