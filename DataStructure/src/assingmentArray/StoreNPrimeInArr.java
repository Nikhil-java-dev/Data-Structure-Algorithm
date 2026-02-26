package assingmentArray;

public class StoreNPrimeInArr {
	public static void main(String[] args) {
		int n = 20;
		int[] p = storeNPrimeNumber(n);
		for(int x : p) {
			System.out.print(x + " ");
		}
		
	}
	
	public static int[] storeNPrimeNumber(int n) {
		int[] primes = new int [n];
		int index = 0;
		for(int i = 2; ; i++) {
			if(isPrime(i)) {
				primes[index++] = i;
			}
			if(index >= n)
				return primes;
		}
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
