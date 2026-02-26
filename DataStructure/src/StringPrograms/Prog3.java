package StringPrograms;

public class Prog3 {
	public static void main(String[] args) {
		String s1 = "MOHAN";
		System.out.println("MOHAN" == s1.toUpperCase());
		String s2 = "mohan";
		System.out.println("----------------");
		System.out.println(s2 == s1.toLowerCase());
		System.out.println("---------------");
		String s3 = new String("MOHAN");
		System.out.println(s1.equals(s3));
		System.out.println("---------------");
		System.out.println(s3 == s3.toUpperCase());
		System.out.println("---------------");
		String s4 = s1.concat(" singh");
		System.out.println(s4);
		System.out.println(s1 + "kumar");
		System.out.println(s1 + s2);
		s3 = s3.concat(" singh");
		System.out.println("---------------");
		String x = "ab";
		String y = "cd";
		String z = x + y;
		String w = "ab" + "cd";
		System.out.println(w == z.intern());
		}
}
