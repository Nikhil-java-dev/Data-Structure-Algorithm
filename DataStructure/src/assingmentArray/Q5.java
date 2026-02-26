package assingmentArray;

public class Q5 {
	public static void main(String[] args) {
		String [] names = {"Mohan", "Rohan", "Shohan", "Manmohan"};
		String biggest = names[0];
		int count = 0;
		for(int i = 0; i < names.length; i++) {
			if(names[i].length() > biggest.length())
				biggest = names[i];
		}
		for(String name : names) {
			if(name.length() % 2 == 0)
				System.out.println("String charecter which has even number: " + name);
			count++;
		}
		System.out.println("Biggest is: " + biggest);
		System.out.println("Count is: " + count);
		}
	}
