package assingmentArray;

import java.util.Scanner;

public class Q49 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] a = {0, 7, 11, 8, 6, 6, 5, 7, 10, 10, 7, 7, 5, 9, 4, 6, 8};
		int range = sc.nextInt();
		int count = 0;
		int[] res = freArray(a);
		for(int i = 0; i <= range; i++) {
			if(i < res.length && res[i] > 0) {
				System.out.println(i);
				count++;
			}
		}
		System.out.println("total" + count);
		sc.close();
	}
	
	public static int[] freArray(int[] a) {
		int max = a[0];
		int min = a[0];
		for(int x : a) {
			if(x > max)
				max = x;
			else if(x < min)
				min = x;
		}
		int [] fre = new int[max - min + 1];
		for(int x : a) {
			fre[x - min]++;
		}
		for(int i = 0; i < fre.length; i++)
			System.out.println(i + min + " -> " + fre[i]);
		return fre;
	}
}
