package practiceArray;

public class CountEvenOdd {
	public static void main(String[] args) {
		int a[] = {5, 1, 4, 3, 12, -6};
		countEvenOdd(a);
	}
	
	public static void countEvenOdd(int[] a) {
		if(a == null || a.length == 0)
			return;
		int eve = 0;
		int odd = 0;
		for(int x : a) {
			if(x % 2 == 0) {
				eve++;
			} else {
				odd++;
			}
		}
		System.out.println("Even Count: " + eve + "\tOdd Count is: " + odd);
	}
}
