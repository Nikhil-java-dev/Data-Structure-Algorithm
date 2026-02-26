package StringPrograms;

public class Prog7 {
	void main(){
		String s1 ="eab";
		String s2 = new String("ab");
		String s3 = "cdeab";
		String s4 = s3.substring(2);
		System.out.println(s4);
		System.out.println("--------------");
		System.out.println(s1 == s2);
		System.out.println("--------------");
		System.out.println(s1 == s4);
		System.out.println("--------------");
		System.out.println(s2 == s4);
	}
}
