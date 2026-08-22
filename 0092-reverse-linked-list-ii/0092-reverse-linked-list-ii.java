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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left==right){
            return head;
        }
        ListNode prev=null;
        ListNode curr=head;
        for(int i=0;curr!=null && i<left-1;i++){
            prev=curr;
            curr=curr.next;
        }
        ListNode first=prev;
        ListNode newend=curr;
        ListNode fnext=curr.next;
        for(int i=0;i<right-left+1;i++){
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

        return head;
    }
}