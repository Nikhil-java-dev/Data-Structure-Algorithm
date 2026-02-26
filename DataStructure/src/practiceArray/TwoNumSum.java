package practiceArray;

import java.util.HashMap;
import java.util.Map;


public class TwoNumSum {
    public static void main(String[] args) {
        int a[] = {2, 10, 15, 20, 28, 35, 6, 50};
        int target = 43;

        int[] res = twoNumSum(a, target);

        if (res.length == 0) {
            System.out.println("No two numbers found that sum up to the target.");
        } else {
            System.out.println("Indices: " + res[0] + " and " + res[1]);
            System.out.println("Numbers: " + a[res[0]] + " and " + a[res[1]]);
        }
    }

    public static int[] twoNumSum(int[] a, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < a.length; i++) {
            int complement = target - a[i];

            // ✅ using getOrDefault
            int index = map.getOrDefault(complement, -1);

            if (index != -1) {
                return new int[]{i, index};
            }

            map.put(a[i], i);
        }

        return new int[] {};
    }
}
