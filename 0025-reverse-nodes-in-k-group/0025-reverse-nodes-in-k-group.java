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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(k<2 || head==null){
            return head;
        }
        ListNode prev=null;
        ListNode curr=head;
        while(true){
        ListNode first=prev;
        ListNode newend=curr;
        ListNode fnext=curr.next;
        ListNode temp = curr;

            for (int i = 0; i < k; i++) {
                if (temp == null) {
                    return head;
                }
                temp = temp.next;
            }
        for(int i=0; i<k;i++){
            curr.next=prev;
            prev=curr;
            curr=fnext;
            if(fnext!=null){
                fnext=fnext.next;
            }
        }
        if(first!=null){
            first.next=prev;
        }
        else{
            head=prev;
        }
        newend.next=curr;
        if(curr==null){
            break;
        }
        prev=newend;
        }

        return head;
    }
}