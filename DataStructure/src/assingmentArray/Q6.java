package assingmentArray;

public class Q6 {
	public static void main(String[] args) {
		int [] a = {2, 5, 4, 3, 6};
		changeValue(a);
	}
	
	public static void changeValue(int [] a) {
		int sum = 0;
//		for(int i = 0; i < a.length; i++) 
//			sum = sum + a[i];
//		for(int j = 0; j < a.length; j++)
//			a[j] = sum - a[j];
//		for(int j = 0; j < a.length; j++)
//			System.out.println(a[j] + " ");
		for(int x : a) {
			sum = sum + x;
		}
		
		for(int j = 0; j < a.length; j++) {
			a[j] = sum - a[j];
		}
		for(int x: a)
			System.out.println(x + " ");
			}
	}
