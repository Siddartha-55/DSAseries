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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> sol = new ArrayList<>();
        if(root.left == null && root.right == null){
            sol.add(String.valueOf(root.val));
            return sol;
        }
        paths(root.left, sol, String.valueOf(root.val));
        paths(root.right, sol, String.valueOf(root.val));
        return sol;
    }
    public void paths(TreeNode root, List<String> sol, String s){
        if(root == null) return;
        if(root.left == null && root.right == null){
            s += "->" + String.valueOf(root.val);
            sol.add(s);
            return;
        }

        s += "->" + String.valueOf(root.val);
        paths(root.left, sol, s);
        paths(root.right, sol, s);
        
    }
}