package practiceArray;

public class CountingEvenAndOdd {
	public static void main(String[] args) {
		int [] a = {1, 3, 5, 8, 9, 11, 14, 16};
		countEvenOdd(a);
	}
	
	public static void countEvenOdd(int [] a) {
		if(a == null || a.length == 0) {
			return;
		}
		int countOdd = 0;
		int countEven = 0;
		for(int x : a) {
			if(x % 2 == 0)
				countEven++;
			else
				countOdd++;
		}
		System.out.println("Even numbers are: " + countEven + "\tOdd numbers are: " + countOdd);
	}
}
