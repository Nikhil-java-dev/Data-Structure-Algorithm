package assingmentArray;

import java.util.NoSuchElementException;

public class Majority {
	public static void main(String[] args){
		int[] a={8, 6, 8, 5, 5, 8, 6, 10, 8, 8, 7, 8, 8, 8, 8, 8};
		try{
			int majorityElement=getMajorityElement(a);	
			System.out.println("Majority Elelment is: "+majorityElement);
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}	
	}
	public static int getMajorityElement(int[] a){
		int max = a[0];
        int min = a[0];
        for(int x : a){
            if(x > max){
                max = x;
            } else if(x < min){
                min = x;
            }
        }
        int [] freq = new int[max - min + 1];
        for(int x : a){
            freq[x - min]++;
        }
        for(int i = 0; i < freq.length; i++){
            if(freq[i] > a.length / 2){
                return i + min;
            }
        } 
	throw new NoSuchElementException("Element is NOT Availaible");
	}		
}


