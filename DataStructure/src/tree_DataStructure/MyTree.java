package tree_DataStructure;

import java.util.ArrayList;
import java.util.List;

public class MyTree {
	private Node root;
	
	class Node{
		Node left;
		Node right;
		Node next;
		int data;
		
		Node(int data){
			this.data = data;
		}
		
		
	}
	
	//add Node
	public void addNode(int data) {
		root = addRec(root, data);
	}
	public Node addRec(Node root, int data) {
		Node newNode = new Node(data);
		if(root == null) {
			root = newNode;
			return root;
		}
		if(data <= root.data) {
			root.left = addRec(root.left, data);
		} else if(data >= root.data) {
			root.right = addRec(root.right, data);
		}
		return root;
	}
	
	//printValues
	public void PrintValues() {
		System.out.println("traversing left");
		traverseLeft();
		System.out.println("traversing right");
		traverseRight();
	}
	
	//traverseLeft
	public void traverseLeft() {
		Node temp = root;
		if( root.data >= temp.data) {
			while(temp != null) {
				System.out.print(temp.data + " -> ");
				temp = temp.left;
			}
			System.out.println("NULL");
		}
	}
	
	//traverseLeft
	public void traverseRight() {
		Node temp = root;
		if(temp.data >= root.data) {
			while(temp != null) {
				System.out.print(temp.data + " -> ");
				temp = temp.right;
			}
			System.out.println("NULL");
		}
	}
	
	//getter method
	public Node getRoot() {
		return root;
	}
	
	public void inOrder() {
	    inOrder(root);
	    
	}
	
	public void inOrder(Node root) {
		if(root == null)
			return;
		inOrder(root.left);
		System.out.print(root.data + " ");
		inOrder(root.right);
		
		
	}
	
	// inOrder traversal
	public static List<Integer> inOrderTraversal(Node root) {
		List<Integer> l1 = new ArrayList<>();
		inOrder(root, l1);
		return l1;
		
	}
	
	public static void inOrder(Node root, List<Integer> l1) {
		if(root == null)
			return;
		
		inOrder(root.left, l1);
		l1.add(root.data);
		inOrder(root.right, l1);
	}
	
	// preOrderTraversal
	public static List<Integer> preOrderTraversal(Node root) {
		List<Integer> l1 = new ArrayList<>();
		preOrder(root, l1);
		return l1;
		
	}
	
	public static void preOrder(Node root, List<Integer> l1) {
		if(root == null)
			return;
		
		l1.add(root.data);
		preOrder(root.left, l1);
		preOrder(root.right, l1);
	}
	
	// postOrderTraversal
		public static List<Integer> postOrderTraversal(Node root) {
			List<Integer> l1 = new ArrayList<>();
			postOrder(root, l1);
			return l1;
			
		}
		
		public static void postOrder(Node root, List<Integer> l1) {
			if(root == null)
				return;
			
			postOrder(root.left, l1);
			postOrder(root.right, l1);
			l1.add(root.data);
		}
}
