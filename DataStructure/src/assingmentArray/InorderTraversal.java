package assingmentArray;

import java.util.*;

public class InorderTraversal {
	
	 // Definition for a binary tree node.
	 public class TreeNode {
	      int val;
	      TreeNode left;
	      TreeNode right;
	      TreeNode() {}
	      TreeNode(int val) { this.val = val; }
	      TreeNode(int val, TreeNode left, TreeNode right) {
	          this.val = val;
	          this.left = left;
	          this.right = right;
	      }
	 }
	class Solution {
	    public List<Integer> inorderTraversal(TreeNode root) {
	        List<Integer> list = new ArrayList<>();
	        inorder(root, list);
	        return list;
	    }

	    public void inorder(TreeNode root, List<Integer> list){
	        if(root == null){
	            return;
	        }
	        inorder(root.left, list);
	        list.add(root.val);
	        inorder(root.right, list);
	    }
	}
	    public static void main(String[] args) {
	        InorderTraversal obj = new InorderTraversal();
	        Solution sol = obj.new Solution();

	        TreeNode root = obj.new TreeNode(1);
	        root.right = obj.new TreeNode(2);
	        root.right.left = obj.new TreeNode(3);

	        List<Integer> list = sol.inorderTraversal(root);
	        System.out.println(list); // Output: [1, 3, 2]
	    }
	}

