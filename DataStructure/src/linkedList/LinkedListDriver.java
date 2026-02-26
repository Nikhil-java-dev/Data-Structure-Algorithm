package linkedList;

public class LinkedListDriver {
	public static void main(String[] args) {
	House h1 = new House();
	Bulb b1 = new Bulb("RED");
	h1.head = b1;
	Bulb b2 = new Bulb("GREEN");
	h1.head.next = b2;
	Bulb b3 = new Bulb("YELLOW");
	h1.head.next.next = b3;
	Bulb temp = h1.head;
	while(temp != null) {
		System.out.print(temp.color + " -> ");
		temp = temp.next;
	}
	System.out.println("NULL");
	System.out.println("=========CountBulb===========");
	int count = 0;
	Bulb temp2 = h1.head;
	while(temp2 != null) {
		count++;
		temp2 = temp2.next;
	}
	System.out.println("Total Count Of Bulb is: " + count);
	System.out.println("=============================");
	System.out.println("Now Total Bulb Is... ");
	h1.head.next = h1.head.next.next;
	Bulb temp3 = h1.head;
	while(temp3 != null) {
		System.out.print(temp3.color + " -> ");
		temp3 = temp3.next;
	}
	System.out.println("NULL");
	int count1 = 0;
	Bulb temp4 = h1.head;
	while(temp2 != null) {
		count1++;
		temp4 = temp4.next;
	}
	System.out.println("Total Count Of Bulb is: " + count1);
	System.out.println("=============================");
	}
}
