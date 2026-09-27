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
    public boolean isCousins(TreeNode root, int x, int y) {
        if(root==null){
            return false;
        }
        TreeNode xx=node(root,x);
        TreeNode yy=node(root,y);
        return level(root,xx,0)==level(root,yy,0) && !siblings(root,xx,yy);
    }

    public static TreeNode node(TreeNode root,int x){
        if(root==null){
            return null;
        }
        if(root.val==x){
            return root;
        }
        TreeNode left=node(root.left,x);
        if(left!=null){
            return left;
        }
        return node(root.right,x);
    }

    public static int level(TreeNode node,TreeNode target,int l){
        if (node==null){
            return -1;
        }
        if(node==target){
            return l;
        }
        int n=level(node.left,target,l+1);
        if(n!=-1){
            return n;
        }
        return level(node.right,target,l+1);
    }
    public static boolean siblings(TreeNode node,TreeNode xx,TreeNode yy){
        if(node==null){
            return false;
        }
        if((node.left==xx && node.right==yy) || (node.left==yy && node.right==xx)){
            return true;
        }
        if(siblings(node.left,xx,yy)){
            return true;
        }
        if (siblings(node.right,xx,yy)){
            return true;
        }
        return false;
    }
}