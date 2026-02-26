package StringPrograms;

public class CheckStringBuilder {
	public static void main(String[] args) {
		StringBuilder sb1 = new StringBuilder("mohan");
		StringBuilder sb2 = new StringBuilder("mohan");
		System.out.println(sb1 == sb2);
		System.out.println("---------------------");
		System.out.println(sb1.equals(sb2));
		System.out.println("---------------------");
		System.out.println(sb1.toString().equals(sb2));
		System.out.println("---------------------");
		System.out.println(sb1.toString().equals(sb2.toString()));
	}
}
