package assingmentArray;

public class Shift0Left1Right {
	public static void main(String[] args) {
		int [] a = {0, 1, 1, 0, 0, 0, 1, 1, 0};
		shift01(a) ;
			
	}
	
	public static void shift01(int[] a) {
		int countZeros = 0;
		for(int x : a) {
			if(x == 0)
				countZeros++;
		}
        for(int i = 0; i < a.length; i++){
            if(i < countZeros)
                a[i] = 0;
            else
            	a[i] = 1;
        }
        for(int x : a) {
        	System.out.print(x + " ");
        }
    }
}