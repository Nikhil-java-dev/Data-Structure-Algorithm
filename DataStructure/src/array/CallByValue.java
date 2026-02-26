package array;

public class CallByValue {
	public static void main(String[] args){
		int x=20;
		System.out.println(x);
		change(x);
		System.out.println(x);			
	}

	public static void change(int  x){
		x=1234567;
	}

	public static void displayValues(int[] arr){
		for(int x:arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

}