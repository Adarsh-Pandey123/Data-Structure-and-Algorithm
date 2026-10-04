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
    public int sumNumbers(TreeNode root) {
        int sum=0;
        List<Integer> ans=solve(root,0,new ArrayList<>());
        for(int i=0;i<ans.size();i++){
            sum+=ans.get(i);
        }
        return sum;

    }
    List<Integer> solve(TreeNode node,int n,List<Integer> list){
        if(node==null){
            return list;
        }
        if (node.left==null && node.right==null){
            list.add(n*10+node.val);
            return list;
        }
        solve(node.left,(n*10)+node.val,list);
        solve(node.right,(n*10)+node.val,list);

        return list;
    }
}