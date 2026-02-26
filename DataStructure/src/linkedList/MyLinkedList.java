package linkedList;
//https://leetcode.com/problems/linked-list-cycle/description/
public class MyLinkedList {
	private Node head;
	class Node{
		int val;
		Node next;
		
		Node(int val){
			this.val = val;
		}
	}
	
	//To add Last Value
	public void addLast(int val) {
		Node newNode = new Node(val);
		if(head == null) {
			head = newNode;
			return;
		}
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode; 
	}
	
	//To Print Value
	public void ptrintValues() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.val + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}
	
	//To add First Value
	public void addFirst(int val) {
		Node newNode = new Node(val);
		newNode.next = head;
		head = newNode;
	}
	
	//To get List Size
	public int size() {
		int count = 0;
		Node temp = head;
		while(temp != null) {
			count++;
			temp = temp.next;
		}
		return count;
	}
	
	//To get First Value
	public int getFirst() {
		if(head == null) {
			System.out.println("List is Empty");
			return -1;
		}
		return head.val;
	}
	
	//To get Last Value
	public int getLast() {
		Node temp = head;
		while(temp.next != null) {
			if(head == null) {
				System.out.println("List is Empty");
				return -1;
			}
			temp = temp.next;
		}
		return temp.val;
	}
	
	//To get Middle Value
	public int getMiddle() {
		if(head == null) {
			System.out.println("List is Empty");
			return -1;
		}
		Node fast = head;
		Node slow = head;
		while(fast != null && fast.next != null) {
			fast = fast.next.next;
			slow = slow.next;
		}
		return slow.val;
	}
	
	// To check Empty
	public boolean isEmpty() {
		return head == null;
	}
	
	//To Clear Values
	public void clear() {
		head = null;
	}
	
	//To Remove First
	public void removeFirst() {
		if(head.next == null)
			head = null;
		head = head.next;
	}
	
	//To Remove Last
	public void removeLast() {
		if(head == null)
			return;
		if(head.next == null) {
			head = null;
			return;
		}
		Node temp = head;
		while(temp.next.next != null) {
			temp = temp.next;
		}
		temp.next = null;
	}
	//delete middle node
	public Node deleteNode() {
		Node prev = head;
        Node slow = head;
        Node fast = head;
        if(head == null || head.next == null){
            head = null;
            return head;
        }
        while(fast != null && fast.next != null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = slow.next;
        return head;
    }
	
	//return middle on word
	public Node getMiddleToLast() {
		if(head == null){
	        throw new IllegalArgumentException("list is emptyt");
	        }
	        Node slow = head;
	        Node fast = head;
	        while(fast != null && fast.next != null){
	            slow = slow.next;
	            fast = fast.next.next;
	        }
	        return slow;
	    }
	
	//get Nth Node
	public Node getNthNodeEnd(int n) {
		if(head == null) {
			throw new IllegalArgumentException("list is empty");
		}
		Node slow = head;
		Node fast = head;
		for(int i = 0; i < n; i++) {
			if(fast == null) {
				throw new IllegalArgumentException("list is empty");
			}
			fast = fast.next;
		}
		while(fast.next != null) {
			fast = fast.next;
			slow = slow.next;
		}
		return slow;
	}
	
	//To remove duplicates
	public Node removeDuplicates() {
		Node temp = head;
		while(temp != null && temp.next != null) {
			if(temp.val == temp.next.val) {
				temp.next = temp.next.next;
			} else {
				temp = temp.next;
			}
		}
		return head;
	}
	
	//To reverse LinkedList
	public Node reverseLinkedList() {
		Node prev = null;
		Node current = head;
		Node next = null;
		while(current != null) {
			next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}
		head = prev;
		return head;
	}
	
	//To merge Two LinkedList
	public Node mergeTwoSortedLinked(Node l1, Node l2) {
		Node l3 = new Node(0);
		Node current = l3;
		while(l1 != null && l2 != null) {
			if(l1.val <= l2.val) {
				current.next = l1;
				l1 = l1.next;
			} else {
				current.next = l2;
				l2 = l2.next;
			}
			current = current.next;
		}
		if(l1 != null)
			current.next = l1;
		if(l2 != null)
			current.next = l2;
		return l3.next;
	}
	
	//To remove nth node
	public Node removeNthNode(int n) {
		if(head == null) {
			throw new IllegalArgumentException("list is empty");
		}
		Node prev = head;
		Node slow = head;
		Node fast = head;
		for(int i = 0; i < n; i++) {
			if(fast == null) {
				throw new IllegalArgumentException("list is empty");
			}
			fast = fast.next;
		}
		while(fast.next != null) {
			prev = slow;
			fast = fast.next;
			slow = slow.next;
		}
		prev.next = slow.next;
		return head;
		
	}
}

