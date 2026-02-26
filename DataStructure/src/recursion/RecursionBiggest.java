package recursion;
import java.util.Scanner;
public class RecursionBiggest {
	
	static Scanner sc = new Scanner(System.in);
	static int big = 0;
	
	public static void main(String[] args) {
		getBig();
		System.out.println("Biggest is : " + big);
	}
	
	public static void getBig() {
		System.out.println("Enter the number");
		int a = sc.nextInt();
		big = big > a ? big : a;
		System.out.println("press y / Y to continue...");
		char c = sc.next().charAt(0);
		if(c == 'y' || c == 'Y') {
			getBig();
		}
	}

}
