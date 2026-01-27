/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        String s = "";
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int len = q.size();
            for(int i=0;i<len;i++){
                TreeNode node = q.poll();
                if(node != null){
                    s += String.valueOf(node.val) + " ";
                } else {
                    s += "null ";
                }
                if(node != null){
                    q.offer(node.left);
                    q.offer(node.right);
                }
            }
        }
        return s;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] arr = data.split(" ");
        int idx = 0;
        if(arr[idx].equals("null")){
            return null;
        }
        TreeNode root = new TreeNode(Integer.valueOf(arr[idx]));
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        idx++;
        while(!q.isEmpty()){
            int len = q.size();
            for(int i=0;i<len;i++){
                TreeNode node = q.poll();
                if(arr[idx].equals("null")){
                    node.left = null;
                } else {
                    node.left = new TreeNode(Integer.valueOf(arr[idx]));
                    q.offer(node.left);
                }
                idx++;
                
                if(arr[idx].equals("null")){
                    node.right = null;
                } else {
                    node.right = new TreeNode(Integer.valueOf(arr[idx]));
                    q.offer(node.right);
                }
                idx++;
                
            }
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));