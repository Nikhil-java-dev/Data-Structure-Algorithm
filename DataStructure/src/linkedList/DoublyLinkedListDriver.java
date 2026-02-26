package linkedList;

public class DoublyLinkedListDriver {
	public static void main(String[] args) {
		DoublyLinkedList list = new DoublyLinkedList();
		list.addAtEnd(6);
		list.addAtEnd(8);
		list.addAtEnd(9);
		System.out.println("print forward traversing");
		list.printValue();
		System.out.println("print backward traversing");
		list.backward();
		
	}
}
