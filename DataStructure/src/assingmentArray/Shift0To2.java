package assingmentArray;

public class Shift0To2 {
	public static void main(String[] args) {
		int [] a = {0, 1, 1, 0, 2, 0, 0, 1, 2, 1, 0};
		shift01(a) ;
			
	}
	
	public static void shift01(int[] a) {
		int countZeros = 0;
		int countOne = 0;
		for(int x : a) {
			if(x == 0)
				countZeros++;
			else if(x == 1)
				countOne++;
		}
        for(int i = 0; i < a.length; i++){
            if(i < countZeros)
                a[i] = 0;
            else if(i < countZeros + countOne)
            	a[i] = 1;
            else
            	a[i] = 2;
        }
        for(int x : a) {
        	System.out.print(x + " ");
        }
    }
}