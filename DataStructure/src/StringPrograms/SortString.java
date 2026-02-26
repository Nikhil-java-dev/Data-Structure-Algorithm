package StringPrograms;

public class SortString {
	public static void main(String[] args) {
		String[] s = {"Zebra", "Apple", "Orange", "Banana"};
		String[] s1 = sortString(s);
		System.out.println("Sorted Strings:");
		for (String str : s1) {
			System.out.println(str);
		}
	}
	
	public static String[] sortString(String[] s) {
		int n = s.length;
		for(int i = 0; i < n -1; i++) {
			for (int j = 0; j < n - i - 1; j++) {
				if (s[j].compareTo(s[j + 1]) > 0) {
					String temp = s[j];
					s[j] = s[j + 1];
					s[j + 1] = temp;
				}
			}
		}
		return s;
	}
}
