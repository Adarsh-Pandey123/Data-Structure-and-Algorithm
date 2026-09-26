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
    /*public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Deque<TreeNode> temp=new LinkedList<>();
        temp.offer(root);
        boolean r=false;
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
            if(r==true){
                Collections.reverse(curr);
                ans.add(curr);
            }
            else{
            ans.add(curr);}
            r=!r;
        }
        return ans;
    }*/
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Deque<TreeNode> temp=new LinkedList<>();
        temp.offer(root);
        boolean r=false;
        while (!temp.isEmpty()){
            List<Integer> curr=new ArrayList<>();
            int n=temp.size();
            for (int i = 0; i < n; i++) {
                if(!r){
                    TreeNode cur=temp.pollFirst();
                    curr.add(cur.val);
                    if (cur.left!=null){
                        temp.offerLast(cur.left);
                    }
                    if (cur.right!=null){
                        temp.offerLast(cur.right);
                    }
                }
                else{
                    TreeNode cur=temp.pollLast();
                    curr.add(cur.val);
                    if (cur.right!=null){
                        temp.offerFirst(cur.right);
                    }
                    if (cur.left!=null){
                        temp.offerFirst(cur.left);
                    }
                }
                
            }
            ans.add(curr);
            r=!r;
        }
        return ans;
    }
}