package recursion;

public class Print10To1 {
	public static void test(int n) {
		if(n <= 10) {
			test(n + 1);
			System.out.println(n);
		}
	}
	
	public static void main(String[] args) {
		System.out.println("main() starts");
		test(1);
		System.out.println("main() ends");
	}
}
