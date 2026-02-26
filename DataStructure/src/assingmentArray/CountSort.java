package assingmentArray;

public class CountSort {
	public static void main(String[] args){
		int[] a={8, 6, 8, 5, 5, 8,-2, 5,5,5,5,5,5,6, 10, 8, 8, 7};
		System.out.println("Before Sorting: ");
		for(int x:a)
			System.out.print(x+" ");
		sort(a);
		System.out.println("\nAfter Sorting: ");
		for(int x:a)
			System.out.print(x+" ");
	}
	public static void sort(int[] a){
		int min=a[0], max=a[0];
		for(int x:a){
			if(x>max)
				max=x;
			else if(x<min)
				min=x;
		}
		int[] freq=new int[max-min+1];
		for(int i=0;i<a.length;i++){
			freq[a[i]-min]++;
		}
		int p=0;
		
		for(int i=0;i<freq.length;i++){
			while(freq[i]-- >0){
				a[p++]=i+min;
			}
		}
	}		
}







