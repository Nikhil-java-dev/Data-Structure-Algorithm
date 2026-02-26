package assingmentArray;

public class Q56 {
	public static void main(String[] args) {
		int[] a = {7, 8, 6, 6, 5, 3, 7, 9, 10, 10, 7, 7, 5, 4, 6, 8};
		freArray(a);
	}
	
	public static void freArray(int[] a) {
		int max = a[0];
		int min = a[0];
		for(int x : a) {
			if(x > max)
				max = x;
			else if(x < min)
				min = x;
		}
		int [] fre = new int[max - min + 1];
		for(int x : a) {
			fre[x - min]++;
		}
		for(int i = 0; i < fre.length; i++)
			if(fre[i] % 2 == 1)
				System.out.println(i + min + " -> " + fre[i]);
		
	}
}
