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
    public TreeNode sortedArrayToBST(int[] nums) {
        return build(nums,0,nums.length-1);
    }
    public TreeNode build(int[] nums,int s,int end){
        if(s>end){
            return null;
        }
        int m=s+(end-s)/2;
        TreeNode root=new TreeNode(nums[m]);
        root.left=build(nums,s,m-1);
        root.right=build(nums,m+1,end);
        return root;
    }
}