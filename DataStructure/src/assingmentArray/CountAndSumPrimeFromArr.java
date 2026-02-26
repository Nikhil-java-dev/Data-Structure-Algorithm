package assingmentArray;

public class CountAndSumPrimeFromArr {
	public static void main(String[] args) {
		int [] a = {0, 1, 3, 0, 5, 0, 0, 7, 2, 1, 11};
		int count = countPrimeFromArr(a);
		System.out.println("\nTotal prime number count is: " +count);
		int sum = sumPrime(a);
		System.out.println("Sum of PrimeNumber From Arr is: " + sum);
	}
	
	public static int countPrimeFromArr(int[] a) {
		int count = 0;
		for(int x : a) {
			if(isPrime(x)) {
				System.out.print(x + " ");
				count++;
				
			}
		}
		return count;
	}
	
	public static int sumPrime(int [] a) {
		int sum = 0;
		for(int x : a) {
			if(isPrime(x)) {
				sum += x;
			}
		}
		return sum;
	}
	
	public static boolean isPrime(int n) {
		if(n < 2)
			return false;
		else if(n == 2 || n == 3)
			return true;
		else if(n % 2 == 0)
			return false;
		for(int i = 3; i * i <= n; i++) {
			if(n % i == 0)
				return false;
		}
		return true;
	}
}

