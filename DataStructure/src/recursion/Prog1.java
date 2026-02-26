package recursion;

public class Prog1 {
	public static void test(int n) {
		if(n <= 3) {
			System.out.println("this is test()");
			test(n + 1);
		}
	}
	
	public static void main(String[] args) {
		System.out.println("main() starts");
		test(1);
		System.out.println("main() ends");
	}
}
