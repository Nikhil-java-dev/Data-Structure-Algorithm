package assingmentArray;

import java.util.NoSuchElementException;

public class KthBiggest {
	public static void main(String[] args) {
		int[] a = {7, 8, 6, 6, 5, 3, 7, 9, 10, 10, 7, 7, 5, 4, 6, 8};
		
		try {
		int p = freArray(a);
		System.out.println(p);
	}catch(Exception e) {
		System.out.println();
	}
}
	
	public static int freArray(int[] a) {
		int max = a[0];
		int min = a[0];
		for(int x : a) {
			if(x > max)
				max = x;
			else if(x < min)
				min = x;
		}
		int [] freq = new int[max - min + 1];
		for(int x : a) {
			freq[x - min]++;
		}
		int k = 3;
		int count = 0;
		for(int i = 0; i < freq.length; i++) {
			while(freq[i] > 0) {
				count++;
				if(count == k) {
					return i + min;
				}
				freq[i]--;
				}
			}
		throw new NoSuchElementException("empty");
	}
}

