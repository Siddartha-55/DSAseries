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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if(root == null) return new ArrayList<>();
        List<List<Integer>> sol = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        boolean reverse = false;
        q.offer(root);
        while(!q.isEmpty()){
            int len = q.size();
            List<Integer> lis = new ArrayList<>();
            for(int i=0;i<len;i++){
                TreeNode node = q.poll();
                lis.add(node.val);
                if(node.left != null) q.offer(node.left);
                if(node.right != null) q.offer(node.right);
            }
            if(reverse){
                Collections.reverse(lis);
            }
            reverse = !reverse;
            sol.add(lis);
        }
        return sol;
    }
}