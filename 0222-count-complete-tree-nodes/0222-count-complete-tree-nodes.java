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
    public int countNodes(TreeNode root) {
        if(root==null){
            return 0;
        }
        TreeNode temp=root;
        int lh=0;
        while(temp!=null){
            lh++;
            temp=temp.left;
        }
        temp=root;
        int rh=0;
        while(temp!=null){
            rh++;
            temp=temp.right;
        }

        if(lh==rh){
            return (1<<lh)-1;
        }
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}