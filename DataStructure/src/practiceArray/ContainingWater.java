package practiceArray;

public class ContainingWater {
	public static void main(String[] args) {
		int a[] = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
		int c = containingWater(a);
		System.out.println("maximum water contain is: " + c + "unit");
	}

	public static int containingWater(int[] a) {
		int start = 0;
		int end = a.length - 1;
		int maxArea = 0;
		while (start < end) {
			int w = end - start;
			int h;
			if (a[start] <= a[end])
				h = a[start++];
			else
				h = a[end--];
			int area = w * h;
			if (area > maxArea)
				maxArea = area;
		}
		return maxArea;
	}
}
