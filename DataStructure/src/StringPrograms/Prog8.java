package StringPrograms;

public class Prog8 {
	public static void main(String[] args) {
		String s1 = "Madam";
		StringBuilder sb = new StringBuilder(s1);
		System.out.println(sb.reverse());;
		System.out.println(sb.deleteCharAt(2));
	}
}
