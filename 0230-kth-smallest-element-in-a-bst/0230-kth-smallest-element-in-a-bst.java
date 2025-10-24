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
    public int order = 1;
    public int kthSmallest(TreeNode root, int k) {
        if(root == null) return -1;

        if(root.left != null){
            int leftAns = kthSmallest(root.left, k);
            if(leftAns != -1){
                return leftAns;
            }
        }
        if(order == k){
            return root.val;
        }
        order++;
        if(root.right != null){
            int rightAns = kthSmallest(root.right, k);
            if(rightAns != -1){
                return rightAns;
            }
        }

        return -1;
    }
}