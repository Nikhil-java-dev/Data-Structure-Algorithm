package StringPrograms;

import java.util.LinkedHashSet;
import java.util.Set;

public class Permutation {
	public static void main(String[] args) {
		String s = "abc";
		permutation(s);
	}
	
    public static void permutation(String s) {
    	Set<String> p = new LinkedHashSet<>();
    	printPermutation("", s, p);
    	for(String s1 : p) {
    		System.out.println(s1);
    	}
    }
    		
//		printPermutation("", s);
//	}
//	
//	public static void printPermutation(String prefix, String rem) {
//		if(rem.length() == 0) {
//			System.out.println(prefix);
//			return;
//		}
//		
//		for(int i = 0; i < rem.length(); i++) {
//			char c = rem.charAt(i);
//			String left = rem.substring(0, i);
//			String right = rem.substring(i + 1);
//			printPermutation(prefix + c, left + right);
//		}
//	}
    	
    	public static void printPermutation(String prefix, String rem, Set<String> p) {
    		if(rem.length() == 0) {
    			p.add(prefix);
    			return;
    		}
    		for(int i = 0; i < rem.length(); i++) {
    			char c = rem.charAt(i);
    			String left = rem.substring(0, i);
    			System.out.println(left);
    			String right = rem.substring(i + 1);
    			printPermutation(prefix + c, left + right, p);
    			
    		}
    	}
}
