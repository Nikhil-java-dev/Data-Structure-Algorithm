package assingmentArray;

public class Frequency {
	
	public static void main(String[] args) {
		int[] a = {5,5,4,4,3,3,2,1};
		freArray(a);
	
		// TODO Auto-generated method stub

	}
	public static void freArray(int[] a) {
		int freq=1;
		int i=0;
		while(i<=7) {
			if(a[i]==a[i+1]) {
				i++;
				freq++;
			}
			else {
				i++;
				freq=0;
			}
			System.out.print(a[i]+"Freq of element is:: "+ freq);
			
		}
		System.out.print(a[i-1]+" Freq of element is:: " +freq);
		
	}

}
