package recursion;

public class Print1To11 {
	public static void test(int n) {
		if(n <= 10) {
			System.out.println(n);
			test(n + 1);
		} else {
			System.out.println("From else-block:" + n);
		}
	}
	
	public static void main(String[] args) {
		System.out.println("main() starts");
		test(1);
		System.out.println("main() ends");
	}
}
