package linkedList;

public class DoublyLinkedList {
	private Node head;
	class Node{
		int data;
		Node next;
		Node prev;
		
		Node(int data){
			this.data = data;
		}
	}
	
	//add at End
	public void addAtEnd(int data) {
		Node newNode = new Node(data);
		if(head == null) {
			head = newNode;
			return;
		}
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
		newNode.prev = temp;
	}
	
	// Step 1: go to last node
	public void backward() {
		if(head == null) {
			return;
		}
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		// Step 2: move backward using prev pointer
		
		while(temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.prev;
		}
		System.out.println();
		
	}
	
	public void printValue() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();
	}
}
