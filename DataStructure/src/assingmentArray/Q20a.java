package assingmentArray;

public class Q20a {
	public static void main(String[] args) {
		//Scanner sc = new Scanner(System.in);
		int[] a = {10, 20, 30, 40, 50, 60, 70};
		int index = 6;
		int[] b = getRemoveAtPosition(a, index);
		for(int x : b)
			System.out.print(x + " ");
		
	}
	
	public static int[] getRemoveAtPosition(int[] a, int index) {
		if(index < 0 || index >= a.length) {
			System.out.println("invalid");
			return a;
		}
		int [] b = new int[a.length - 1];
		for(int i = 0; i < b.length; i++) {
			if(i < index)
				b[i] = a[i];
			else
				b[i] = a[i + 1];
		}
		
		return b;
	}
}
