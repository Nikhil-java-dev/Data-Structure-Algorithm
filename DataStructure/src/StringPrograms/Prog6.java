package StringPrograms;

public class Prog6 {
	public static void main(String[] args) {
		String s1 = "MOHAN";
		System.out.println(s1 == s1.toUpperCase());
		
		String s2 = new String("MOHAN");
		System.out.println(s2 == s2.toUpperCase());
		String s3 = "mohan";
		String s4 = s3.toLowerCase();
		System.out.println(s4 == s3);
		System.out.println("--------------------");
		System.out.println("mohan" == s2.toLowerCase());
		System.out.println(s1.concat(s2));
		
		}
}
