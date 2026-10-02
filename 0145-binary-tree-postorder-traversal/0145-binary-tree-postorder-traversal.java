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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        return solve(root,ans);
    }
    public static List<Integer> solve(TreeNode node,List<Integer> ans){
        if(node==null){
            return ans;
        }
        solve(node.left,ans);
        solve(node.right,ans);
        ans.add(node.val);
        return ans;
    }
}