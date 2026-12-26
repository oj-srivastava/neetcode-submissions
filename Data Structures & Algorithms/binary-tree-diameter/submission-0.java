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
    int maxDiameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        int left=0, right=0;
        if(root.left!=null){
            left = height(root.left);
        }
        if(root.right!=null){
            right = height(root.right);
        }
        maxDiameter = Integer.max(maxDiameter, left+right);

        return maxDiameter;
    }

    public int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int left=0;
        int right=0;
        if(root.left!=null){
            left = height(root.left);
        }
        if(root.right!=null){
            right = height(root.right);
        }
        maxDiameter = Integer.max(maxDiameter, left+right);
        return Integer.max(right, left) + 1;
    }
}
