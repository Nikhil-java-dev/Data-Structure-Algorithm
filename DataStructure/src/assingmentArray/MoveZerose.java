package assingmentArray;

public class MoveZerose {
	public static void main(String[] args) {
		int [] a = {7, 0, 2, 6, 0, 4};
		moveZeroes(a) ;
			
	}
	
	public static void moveZeroes(int[] a) {
        for(int i = 0,j = 0; i < a.length; i++){
            if(a[i] != 0){
                if(i != j){
                    a[j] = a[i];
                    a[i] = 0;
                }
                j++;
            }
        }
        for(int x : a) {
        	System.out.print(x + " ");
        }
    }
}