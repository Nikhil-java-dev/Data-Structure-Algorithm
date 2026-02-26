package practiceArray;

public class TrapingRainWater {
	public static void main(String[] args) {
		int [] a = {1, 2, 1, 1, 3, 2, 1, 2, 1};
		int w = trapingWater(a);
		System.out.println(w);
	}
	
	public static int trapingWater(int[] a) {
		int start = 0;
		int end = a.length - 1;
		int leftMax = a[0];
		int rightMax = a[end];
		int water = 0;
		while(start < end) {
			if(a[start] <= a[end]) {
				if(a[start] > leftMax)
					leftMax = a[start];
				else
					water = water + leftMax - a[start];
				start++;
			} else {
				if(a[end] > rightMax)
					rightMax = a[end];
				else
					water = water + rightMax - a[end];
				end--;
			}
		}
		return water;
	}
}
