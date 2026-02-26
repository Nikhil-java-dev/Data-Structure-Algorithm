package practiceArray;

public class HeapSortMinHeap {
	public static void main(String[] args) {
	int [] a= {8,4,7,9,3,6,2,1,5};
	heapSort(a);
	for(int num : a) {
        System.out.print(num + " ");
	}
	
	}
	
	public static void heapSort(int[] a) {
		int n = a.length;
		// Build min heap
		for(int i = n / 2 - 1; i >= 0; i--) {
			minHeapify(a, i, n);
		}
		
		for(int i = n-1; i >= 0; i--) {
			swap(a, i, 0);
			minHeapify(a, 0, i);
		}
		
	}
	
	public static void minHeapify(int[] a, int i, int n) {
		int smallest = i;
		int left = 2 * i + 1;
		int right = 2 * i + 2;
		if(left < n && a[left] < a[smallest]) {
			smallest = left;
		}
		
		if(right < n && a[right] < a[smallest]) {
			smallest = right;
		}
		if(i != smallest) {
			swap(a, i, smallest);
			minHeapify(a, smallest, n);
		}
	}
	
	public static void swap(int[] a, int i, int j) {
		int temp = a[i];
		a[i] = a[j];
		a[j] = temp;
	}
}
