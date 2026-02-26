package linkedList;

import linkedList.MyLinkedList.Node;

public class MyLinkedListDriver {
	public static void main(String[] args) {
		MyLinkedList list = new MyLinkedList();
		System.out.println(list.getFirst());
		list.addFirst(2);
		list.addFirst(3);
		list.addFirst(4);
		list.addFirst(5);
		list.addFirst(6);
		list.addFirst(7);
		list.addFirst(8);
		list.addFirst(9);
		list.addFirst(10);
		list.addFirst(11);
		list.addFirst(12);
		System.out.println();
		list.ptrintValues();
		System.out.println("Count is: " + list.size());
		list.getMiddleToLast();
		list.ptrintValues();
		Node temp = list.getNthNodeEnd(2);
		System.out.println(temp.val);
		list.ptrintValues();
		Node temp1 = list.removeNthNode(5);
		System.out.println(temp1.val);
		list.ptrintValues();
		//list.removeDuplicates();
		//list.ptrintValues();
//		list.reverseLinkedList();
//		list.ptrintValues();
//		
	}
}
	
