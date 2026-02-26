package linkedList;

public class CycleDriver {
	public static void main(String[] args) {
		DetectCycle c = new DetectCycle();
		c.addFirst(5);
		c.addFirst(3);
		c.addFirst(2);
		c.addFirst(7);
		c.printValues();
		System.out.println(c.hasCycle());
		
		
	}
}
