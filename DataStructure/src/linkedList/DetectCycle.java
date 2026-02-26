package linkedList;

import linkedList.MyLinkedList.Node;

public class DetectCycle {
	private Node head;
	class Node{
		int val;
		Node next;
		
		Node(int val){
			this.val = val;
		}
	}
		
		//detect cycle in linkedlist
		public  boolean hasCycle() {
			Node fast = head;
			Node slow = head;
			while(fast != null && fast.next != null) {
				slow = slow.next;
				fast = fast.next.next;
				if(fast == slow)
					return true;
			}
			return false;
		}
		
		//add first
		public void addFirst(int val) {
			Node newNode = new Node(val);
			newNode.next = head;
			head = newNode;
		}
		
		//printValues
		public void printValues() {
			Node temp = head;
			while(temp != null) {
				System.out.print(temp.val + " ");
				temp = temp.next;
			}
			System.out.println();
		}
		
	}
