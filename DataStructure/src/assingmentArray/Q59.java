package assingmentArray;

public class Q59 {
	public static void main(String[] args) {
		int[] a = {7, 8, 6, 6, 5, 4, 4, 4, 3, 3, 3, 3, 7, 9, 10, 10, 7, 7, 5, 4, 6, 2, 2, 2, 2, 8};
		freArray(a);
	}
	
	public static void freArray(int[] a) {
		int max = a[0];
		int min = a[0];
		for(int x : a) {
			if(x > max)
				max = x;
			else if(x < min)
				min = x;
		}
		int [] fre = new int[max - min + 1];
		for(int x : a) {
			fre[x - min]++;
		}
		int maxFre = 0;
	    for(int f : fre) {
	        if(f > maxFre) maxFre = f;
	    }
		
		int smallestElement = Integer.MAX_VALUE;
	    for(int i = 0; i < fre.length; i++) {
	        if(fre[i] == maxFre) {
	            int element = i + min;
	            if(element < smallestElement) {
	                smallestElement = element;
	            }
	        }
	    }
	System.out.println(smallestElement + " -> " + maxFre);
	}	
}
