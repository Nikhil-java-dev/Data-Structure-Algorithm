package practiceArray;

public class BuyAndSell {
	public static void main(String[] args) {
		int[] a = { 7, 1, 3, 5, 4, 8, 5, 2 };
		int profit = buyAndSell(a);
		System.out.println("Profit is: " + profit);
	}

	public static int buyAndSell(int[] prices) {
		int buy = prices[0];
		int profit = 0;
		for (int price : prices) {
			if (price < buy)
				buy = price;
			else if (price - buy > profit)
				profit = price - buy;
		}
		return profit;
	}
}
