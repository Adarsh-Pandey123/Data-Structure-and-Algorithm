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
    int max=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        height(root);
        return max;
    }
    public int height(TreeNode node){
        if(node==null){
            return 0;
        }
        int lefth=Math.max(0,height(node.left));
        int righth=Math.max(0,height(node.right));
        int dia=lefth+node.val+righth;
        max=Math.max(max,dia);
        return node.val+Math.max(lefth,righth);
    }
}