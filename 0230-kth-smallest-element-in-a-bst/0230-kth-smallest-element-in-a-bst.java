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
    int count=0;
    public int kthSmallest(TreeNode root, int k) {
        //List<Integer> ans=preorderTraversal(root,new ArrayList<>());
        //return ans.get(k-1);
        return solve(root,k).val;
    }
    public TreeNode solve(TreeNode root, int k){
        if(root==null){
            return null;
        }
        TreeNode left=solve(root.left,k);
        if(left!=null){
            return left;
        }
        count++;
        if (count==k){
            return root;
        }
        return solve(root.right,k);

    }
    /*public List<Integer> preorderTraversal(TreeNode root,List<Integer> ans){
        if(root==null){
            return ans;
        }
        preorderTraversal(root.left,ans);
        ans.add(root.val);
        preorderTraversal(root.right,ans);
        return ans;
    }*/
}