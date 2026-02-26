package assingmentArray;

public class UniqueNumber {
	public static void main(String[] args) {
		int [] a = {7, 4, 3,3, 0, 5, 1, 6};
		boolean m = hasUniqueNumber(a);
		if(m) {
			System.out.println("unique");
		} else {
			System.out.println(" Not unique number");
		}
			
	}
	
	public static boolean hasUniqueNumber(int[] a) {
        int n = a.length;
        for(int i = 0; i < n; i++){
        	int count = 1;
        	for(int j = i + 1; j < n; j++) {
        		if(a[i] == a[j]) {
        			count++;
        			a[j] = a[n - 1];
        			n--;
        			j--;
        		}
        	}
        		if(count > 1)
        			return false;
        }
        return true;
       }
    }