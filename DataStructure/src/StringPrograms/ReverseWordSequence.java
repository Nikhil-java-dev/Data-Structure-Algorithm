package StringPrograms;

public class ReverseWordSequence {
	public static void main(String[] args) {
		String s1 = "Java is       Good";
		String s = reverceWordSequenceString(s1);
		System.out.println(s);
	}
	
	public static String reverceWordSequenceString(String s) {
		String word = "";
		String temp = "";
		for(int i = 0; i < s.length(); i++) {
			char c= s.charAt(i);
			
			if(c != ' ') {
				temp = temp + c;
			}
			
			if(c == ' ' || i == s.length() - 1) {
				word = temp + "     " + word;
				temp = "";
			}
		}
		return word;
	}
}
