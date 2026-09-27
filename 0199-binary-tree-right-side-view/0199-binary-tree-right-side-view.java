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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Deque<TreeNode> temp=new LinkedList<>();
        temp.offer(root);
        while (!temp.isEmpty()){
            int n=temp.size();
            for (int i = 0; i < n; i++) {
                TreeNode cur=temp.poll();
                if (cur.left!=null){
                    temp.offer(cur.left);
                }
                if (cur.right!=null){
                    temp.offer(cur.right);
                }
                if(i==n-1){
                    ans.add(cur.val);}
            }
        }
        return ans;
    }
}