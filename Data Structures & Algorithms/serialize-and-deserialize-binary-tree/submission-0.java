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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        buildString(root, sb);
        String serialized = sb.toString();
        return serialized;
    }

    public void buildString(TreeNode root, StringBuilder sb){
        if(root==null){
            sb.append("#,");
            return;
        }
        sb.append(root.val);
        sb.append(",");
        buildString(root.left, sb);
        buildString(root.right, sb);
        return;
    }

    int idx = 0;

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] vals = data.split(",");
        idx = 0;
        return dfs(vals);
    }

    public TreeNode dfs(String[] vals){
        String token = vals[idx++];
        if (token.equals("#")) {
            return null;
        }
        int val = Integer.parseInt(token);
        TreeNode root = new TreeNode(val);
        root.left = dfs(vals);
        root.right = dfs(vals);
        return root;
    }
}
