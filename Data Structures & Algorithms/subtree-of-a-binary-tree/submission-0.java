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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        boolean subFound = false;
        if(subRoot == null){
            return true;
        } else if(root==null){
            return false;
        }

        if(root.val==subRoot.val){
            subFound = isEquivalent(root.left, subRoot.left) && isEquivalent(root.right, subRoot.right);
        }
        subFound = subFound || isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
        return subFound;
    }

    public boolean isEquivalent(TreeNode p, TreeNode q){
        if(p==null && q==null){
            return true;
        }
        if(p==null || q==null){
            return false;
        }

        return p.val==q.val && isEquivalent(p.right, q.right) && isEquivalent(p.left, q.left);
    }
}
