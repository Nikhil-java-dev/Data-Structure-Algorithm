package StringPrograms;

public class Prog4 {
	public static void main(String[] args) {
		String s1 = "Mohan";
		String s2 = s1;
		System.out.println(s1);
		System.out.println(s2);
		System.out.println("===========");
		s1 = s1.concat(" Singh");
		System.out.println(s1);
		System.out.println(s2);
	}

}