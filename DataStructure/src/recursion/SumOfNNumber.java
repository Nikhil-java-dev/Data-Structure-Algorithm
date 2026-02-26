package recursion;

public class SumOfNNumber {
	public static void main(String[] args) {
		
	int n1 = 10, n2 = 20, n3 = 40, n4 = 50, n5 = 60, n6 = 70,
			 n7 = 80, n8 = 90, n9 = 100,n10 = 110, n11 = 120;
	int sum1 = add(n1, n2);
	int sum2 = add(add(n3, n4), n5);
	int sum3 = add(add(add(n6, n7), add(n8, n9)), add(n10, n11));
	System.out.println("Sum is: " + sum1);
	System.out.println("Sum is: " + sum2);
	System.out.println("Sum is: " + sum3);

}

	public static int add(int a, int b) {
		return a + b;
	}
}
