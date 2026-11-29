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
    public boolean isValidBST(TreeNode root) {
        
        return vbst(root,Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean vbst(TreeNode node,long min, long max){
        if(node == null)return true;

        if(node.val >= max || node.val <=min)return false;

        return vbst(node.left, min, node.val) && vbst(node.right,node.val,max);
    }
}
