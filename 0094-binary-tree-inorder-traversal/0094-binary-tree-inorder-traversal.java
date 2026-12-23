/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> lst = new ArrayList<>();// initiallize the return list
        if(root != null) // initial checking for null trees
            inOrder(root, lst);
        return lst; 
    }
    public static void inOrder(TreeNode root,List<Integer> lst){
        if(root.left != null)//handling LEFT branch(only if exists)
            inOrder(root.left, lst);
        
        lst.add(root.val); // handling current tree node => added to the list after left but before right

        if(root.right != null)//handling RIGHT branch(only if exists)
            inOrder(root.right, lst);
    }
}