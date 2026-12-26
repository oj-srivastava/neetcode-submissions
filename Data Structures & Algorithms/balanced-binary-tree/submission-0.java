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
    boolean isBalanced = true;
    public boolean isBalanced(TreeNode root) {
        if(root==null){
            return isBalanced;
        }
        int left=0,right=0;
        if(root.left!=null){
            left = height(root.left);
        }
        if(root.right!=null){
            right = height(root.right);
        }
        if(Math.abs(right-left)>1){
            isBalanced = false;
        }
        return isBalanced;
    }

    public int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int left=0,right=0;
        if(root.left!=null){
            left = height(root.left);
        }
        if(root.right!=null){
            right = height(root.right);
        }
        if(Math.abs(right-left)>1){
            isBalanced = false;
        }
        return Integer.max(left, right)+1;
    }
}
