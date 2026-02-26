package practiceArray;

public class SumOfTwo {
	public static void main(String[] args) {
		int a[] = {2, 10, 15, 20, 28, 35, 6, 50};
		int target = 43;
		int res[] = sumOfTwo(a, target);
		if (res.length == 0) {
			System.out.println("No two numbers found that sum up to the target.");
		} else {
			System.out.println("Indices: " + res[0] + " and " + res[1]);
			System.out.println("Numbers: " + a[res[0]] + " and " + a[res[1]]);
		}
	}
	
	public static int[] sumOfTwo(int []a, int target) {
		int left = 0;
		int right = a.length - 1;

		while (left < right) {
			int sum = a[left] + a[right];

			if (sum == target) {
				return new int[] { left, right };
			} else if (sum < target) {
				left++;
			} else {
				right--;
			}
		}

		return new int[] {};
	}
}
