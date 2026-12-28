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
    int preIndex = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inOrderPos = new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            inOrderPos.put(inorder[i], i);
        }
        return recursive(inOrderPos, preorder, 0, inorder.length-1);
    }

    public TreeNode recursive(Map<Integer, Integer> inOrderPos, int[] preorder, int start, int end){
        if (start > end) {
            return null;
        }
        int val = preorder[preIndex++];
        int idx = inOrderPos.get(val);
        TreeNode node = new TreeNode(val);
        node.left = recursive(inOrderPos, preorder, start, idx-1);
        node.right = recursive(inOrderPos, preorder, idx+1, end);
        return node;
    }
}
