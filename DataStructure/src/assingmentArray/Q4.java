package assingmentArray;

public class Q4 {
	public static void main(String[] args) {
		String [] names = {"Mohan", "Rohan", "Shohan", "Manmohan"};
		String biggest = names[0];
		int count = 0;
//		for(int i = 0; i < names.length; i++) {
//			if(names[i].length() > biggest.length())
//				biggest = names[i];
//			count++;
//		}
		for(String name : names) {
			if(name.length() > biggest.length())
				biggest = name;
		}
		System.out.println("Biggest is: " + biggest);
		System.out.println("Count is: " + count);
		}
	}
