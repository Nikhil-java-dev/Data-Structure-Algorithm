package assingmentArray;

public class Q21 {
	public static void main(String[] args) {
		//Scanner sc = new Scanner(System.in);
		int[] a = {10, 20, 30, 40, 50, 60, 70};
		int index = 9;
		int val = 25;
		a = getInsertAtPosition(a, index, val);
		for(int x : a)
			System.out.print(x + " ");
		
	}
	
	public static int[] getInsertAtPosition(int[] a, int index, int val) {
		if(index < 0 || index > a.length) {
			System.out.println("invalid! position insert right position");
			return a;
		}
		int [] b = new int[a.length + 1];
		b[index] = val;
		for(int i = 0; i < b.length; i++) {
			if(i < index)
				b[i] = a[i];
			else if(i > index)
				b[i] = a[i - 1];
		}
		
		return b;
	}
}
