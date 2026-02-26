package practiceArray;

import java.util.HashMap;
import java.util.Map;

public class CountPosiNegZero {
	public static void main(String[] args) {
		int [] a = {1, 2,-4, -6, 0, 9};
		int[] count = count(a);
		Map<String, Integer> res = count1(a);
		System.out.println("pos" + res.get("pos"));
		System.out.println("neg" + res.get("neg"));
		System.out.println("zero" + res.get("zero"));
		for(int x : count) {
			System.out.println(x);
		}
		
	}
	
	public static int[] count(int[] a) {
		if(a == null || a.length == 0)
			return new int[] {0, 0, 0};
		int pos = 0;
		int neg = 0;
		int zero = 0;
		for(int x : a) {
			if(x > 0)
				pos++;
			else if(x < 0)
				neg++;
			else
				zero++;
		}
		return new int[] {pos, neg, zero};
	}
	
	public static Map<String, Integer>count1(int[] a){
		Map<String, Integer> m = new HashMap<>();
		m.put("pos", 0);
		m.put("neg", 0);
		m.put("zero", 0);
		for(int x : a) {
			if(x > 0)
				m.put("pos", m.getOrDefault("pos", 0) + 1);
			else if(x < 0)
				m.put("neg", m.getOrDefault("neg", 0) + 1);
			else
				m.put("zero", m.getOrDefault("zero", 0) + 1);
		}
		return m;
	}
}
