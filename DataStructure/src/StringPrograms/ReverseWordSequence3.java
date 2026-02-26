package StringPrograms;
/*
 * avaJ si dooG
 */
public class ReverseWordSequence3 {
	public static void main(String[] args) {
		String s1 = "Java       is       Good";
		String s = reverceWordSequenceString(s1);
		System.out.println(s);
	}
	
	public static String reverceWordSequenceString(String s) {
		String word = "";
		String temp = "";
		for(int i = 0; i < s.length(); i++) {
			char c= s.charAt(i);
			
			if(c != ' ') {
				temp = c + temp;
			}
			
			if((c == ' ' || i == s.length() - 1) && temp.length() > 0) {
				word = word + " " + temp;
				temp = "";
			}
		}
		return word.trim();
	}
}
