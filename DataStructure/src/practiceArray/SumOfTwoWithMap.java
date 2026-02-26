package practiceArray;

import java.util.HashMap;
import java.util.Map;

public class SumOfTwoWithMap {
	public static void main(String[] args) {
		int a[] = {2, 10, 15, 20, 28, 35, 6, 50};
		int target = 43;
		int res[] = sumOfTwoWithMap(a, target);
		if (res.length == 0) {
			System.out.println("No two numbers found that sum up to the target.");
		} else {
			System.out.println("Indices: " + res[0] + " and " + res[1]);
			System.out.println("Numbers: " + a[res[0]] + " and " + a[res[1]]);
		}
	}
		
		public static int[] sumOfTwoWithMap(int []a, int target) {
			Map<Integer, Integer> map = new HashMap<>();
			
			for(int i = 0; i < a.length; i++) {
				int complement = target - a[i];
				
				if (map.containsKey(complement)) {
					return new int[] { i, map.get(complement) };
				}
				
				map.put(a[i], i);
			}
			throw new IllegalArgumentException("No two numbers found that sum up to the target.");
		}
}
