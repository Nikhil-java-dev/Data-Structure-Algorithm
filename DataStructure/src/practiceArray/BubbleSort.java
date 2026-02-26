package practiceArray;

public class BubbleSort {
	public static void main(String[] args) {
		int [] a = {15, 11, 10, 9, 8, 7, 6, 5};
		bubbleSort(a);
		for(int x : a) {
			System.out.print(x + " ");
		}
	}
	
	public static void bubbleSort(int[] a) {
		int n = a.length;
		for(int i = 0; i < n - 1; i++) {
			boolean flag = true;
			for(int j = 0; j < n - 1 - i; j++) {
				if(a[j] > a[j + 1]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
					flag = false;
				}
			}
			if(flag) {
				break;
			}
		}
	}
}
