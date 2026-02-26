package assingmentArray;

public class ContainerWithMostWater {
	public static void main(String[] args) {
		int a[] = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
		int h = containigWater(a);
		System.out.println(h);
	}

	public static int containigWater(int[] height) {
		int start = 0;
		int end = height.length - 1;
		int maxArea = 0;
		while (start < end) {
			int w = end - start;
			int h;
			if (height[start] <= height[end])
				h = height[start++];
			else
				h = height[end--];
			int area = h * w;
			if (area > maxArea)
				maxArea = area;
		}
		return maxArea;
	}
}
