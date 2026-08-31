/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int[] ans={-1,-1};
        ListNode prev=head;
        ListNode curr=head.next;
        ListNode fnext=curr.next;

        int index= 0;
        int first=-1;
        int last=-1;
        int min=Integer.MAX_VALUE;

        while(fnext!=null){
            boolean ismax=curr.val>prev.val && curr.val>fnext.val;
            boolean ismin=curr.val<prev.val && curr.val<fnext.val;

            if(ismax || ismin){
                if(first==-1){
                    first=index;
                }
                if(last!=-1){
                    min=Math.min(min,index-last);
                }
                last=index;
            }
            index++;
            prev=curr;
            curr=fnext;
            fnext=fnext.next;

        }
        if(first==-1 || first==last){
            return ans;
        }
        ans[0]=min;
        ans[1]=last-first;
        return ans;
    }
}