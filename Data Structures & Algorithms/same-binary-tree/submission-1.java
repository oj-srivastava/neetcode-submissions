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
    boolean isEquivalent = true;
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null){
            return isEquivalent;
        } else if(p==null && q!=null){
            isEquivalent = false;
            return false;
        } else if(p!=null && q==null){
            isEquivalent = false;
            return false;
        }
        if(p.val!=q.val){
            isEquivalent = false;
        }
        if(p.left!=null && q.left!=null){
            isSameTree(p.left, q.left);
        } else if(p.left==null && q.left!=null){
            isEquivalent = false;
        } else if(p.left!=null && q.left==null){
            isEquivalent = false;
        }
        if(p.right!=null && q.right!=null){
            isSameTree(p.right, q.right);
        } else if(p.right==null && q.right!=null){
            isEquivalent = false;
        } else if(p.right!=null && q.right==null){
            isEquivalent = false;
        }

        return isEquivalent;

    }
}
