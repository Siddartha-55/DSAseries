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
    int idx = 0;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        idx = postorder.length - 1;
        return helper(inorder, postorder, 0, inorder.length - 1);
    }
    public TreeNode helper(int[] inorder, int[] postorder, int left, int right){
        if(left > right) return null;

        TreeNode root = new TreeNode(postorder[idx]);
        int searchEl = search(inorder, postorder, left, right);
        idx--;

        root.right = helper(inorder, postorder, searchEl + 1, right);
        root.left = helper(inorder, postorder, left, searchEl - 1);

        return root;
    }
    public int search(int[] inorder, int[] postorder, int left, int right){
        for(int i=left;i<=right;i++){
            if(inorder[i] == postorder[idx]){
                return i;
            }
        }
        return -1;
    }
}