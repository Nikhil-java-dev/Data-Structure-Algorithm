package StringPrograms;

public class Prog1 {
	public static void main(String[] args) {
		String s1 = "HelloWorld";
		for(int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            System.out.println("Character at index " + i + " is: " + ch);
            System.out.println("-----------------------");
            for(int j = s1.length() - 1; j >= 0; j--) {
            	                char ch1 = s1.charAt(j);
                System.out.println("Character at index " + j + " is: " + ch1);
            }
	}
	}
}
