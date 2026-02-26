package assingmentArray;

public class BuyAndSell {
	public static void main(String[] args) {
		int[] a = {7, 1, 4, 3, 8, 5};
		int p = buyAndSell(a);
		System.out.println(p);
	}
	
	public static int buyAndSell(int [] prices) {
		int buy = prices[0];
		int profit = 0;
		for(int price : prices) {
			if(price < buy) {
				buy = price;
			} else if(price - buy > profit) {
					profit = price - buy;
			}
		}
		return profit;
	}
}
