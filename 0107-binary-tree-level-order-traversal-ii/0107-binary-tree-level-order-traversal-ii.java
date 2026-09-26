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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> ans= new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<TreeNode> temp=new LinkedList<>();
        temp.offer(root);
        while (!temp.isEmpty()){
            List<Integer> curr=new ArrayList<>();
            int n=temp.size();
            for (int i = 0; i < n; i++) {
                TreeNode cur=temp.poll();
                curr.add(cur.val);
                if (cur.left!=null){
                    temp.offer(cur.left);
                }
                if (cur.right!=null){
                    temp.offer(cur.right);
                }
            }
            ans.add(0,curr);
        }
        //Collections.reverse(ans);
        return ans;

    }
}