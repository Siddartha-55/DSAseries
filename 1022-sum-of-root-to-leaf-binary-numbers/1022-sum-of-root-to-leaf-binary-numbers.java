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
    public int sum = 0;
    public int sumRootToLeaf(TreeNode root) {
        helper(root, "");
        return sum;
    }
    public void helper(TreeNode root, String s){
        if(root == null){
            return;
        }
        if(root.left == null && root.right == null){
            sum += Integer.parseInt(s + String.valueOf(root.val), 2);
            System.out.println(s + " " + sum);
            return;
        }

        s = s + String.valueOf(root.val);
        helper(root.left, s);
        helper(root.right, s);
    }
}