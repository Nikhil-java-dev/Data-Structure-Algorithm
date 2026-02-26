package assingmentArray;

public class SlidingWindow {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6};
		int k=3;
		int res=max(a,k);
		System.out.println(res);
		

	}
	public static int max(int a[],int k) {
		int cSum=0;
		int maxSum=Integer.MIN_VALUE;
		for(int i=0;i<k;i++) {
			cSum=cSum+a[i];
			System.out.println(cSum);
		}
			for(int i=k;i<a.length;i++) {
				cSum=cSum+a[i]-a[i-k];
				if(cSum>maxSum) {
				maxSum = cSum;
				System.out.println("maxSum is:: " +maxSum);
				}
				
				
			}	
		return maxSum;

	}

}
