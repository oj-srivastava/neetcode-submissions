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
    int visited = 0;
    int kthVal = Integer.MIN_VALUE;
    public int kthSmallest(TreeNode root, int k) {
        dfs(root, k);
        return kthVal;
    }

    public void dfs(TreeNode root, int k){
        if(root!=null){
            dfs(root.left, k);
            visited=visited+1;
            if(visited==k){
                kthVal = root.val;
            }
            dfs(root.right, k);
        }
    }
}
