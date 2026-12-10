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
    public boolean isSubBST(TreeNode node,long l,long r){
        if(node==null)return true;
        if(node.val <r && node.val >l){
            return isSubBST(node.left,l,node.val) && isSubBST(node.right,node.val,r);
        }
        return false;
    }
    public boolean isValidBST(TreeNode root) {
        return isSubBST(root, -1l + Integer.MIN_VALUE, 1l + Integer.MAX_VALUE);
    }
}