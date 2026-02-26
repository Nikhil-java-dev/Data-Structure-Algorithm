package tree_DataStructure;

import java.util.List;

public class MyTreeDriver {
	public static void main(String[] args) {
		MyTree m = new MyTree();
		m.addNode(7);
		m.addNode(5);
		m.addNode(3);
		m.addNode(9);
		m.addNode(11);
		m.addNode(13);
		m.PrintValues();
		System.out.println("\n--------------------------------");
		List<Integer> l1 = MyTree.inOrderTraversal(m.getRoot());
		System.out.println("\nInOrder Traversal is: " + l1);
		System.out.println("--------------------------------");
		List<Integer> l2 = MyTree.preOrderTraversal(m.getRoot());
		System.out.println("\npreOrder Traversal is: " + l2);
		System.out.println("--------------------------------");
		List<Integer> l3 = MyTree.postOrderTraversal(m.getRoot());
		System.out.println("\npostOrder Traversal is: " + l3);
	}
}
