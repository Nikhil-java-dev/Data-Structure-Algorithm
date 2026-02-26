package assingmentArray;

public class Q20 {
	public static void main(String[] args) {
		//Scanner sc = new Scanner(System.in);
		int[] a = {10, 20, 30, 40, 50, 60};
		int val = 40;
		getRemoveAtPosition(a, val);
		
	}
	
	public static void getRemoveAtPosition(int[] a, int val) {
		int pos = - 1;
		for(int i = 0; i < a.length; i++) {
			if(a[i] == val) {
				pos = i;
				break;
			}
		}
			if(pos == -1) {
				System.out.println("val is not Found");
				return;
			}
		int [] newA = new int [a.length - 1];
		for(int i = 0,j = 0; i < a.length; i++) {
			if(i == pos)
				continue;
			newA[j++] = a[i];
		}
		
		for(int x : newA) {
			System.out.print(x + " ");
		}
	}
}
