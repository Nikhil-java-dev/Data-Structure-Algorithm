package StringPrograms;

public class ReverseStringUsingStringBuilder {
	public static void main(String[] args) {
		String s1 = "Madam";
		String sb1 = getReverse(s1);
		System.out.println(sb1);
	}
	
	public static String getReverse(String s1) {
		StringBuilder sb1 = new StringBuilder(s1);
		sb1 = sb1.reverse();
		return sb1.toString();
	}
}
