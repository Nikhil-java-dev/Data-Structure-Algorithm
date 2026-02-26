package StringPrograms;

public class SumString {
	public static void main(String[] args) {
	String s1 = "a8b2cd45e2";
	int p = getString(s1);
	System.out.println(p);
	}
	
	public static int getString(String s) {
		int sum = 0;
		for(char c : s.toCharArray()) {
			if(c >= 48 && c <= 57)
				sum = sum + c - 48;
		}
		return sum;
	}
}
