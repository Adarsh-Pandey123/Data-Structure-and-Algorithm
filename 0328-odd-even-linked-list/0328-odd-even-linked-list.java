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
    public ListNode oddEvenList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode ohead=head;
        ListNode evens=head.next;
        ListNode ehead=evens;
        while(ehead!=null && ehead.next!=null){
            ohead.next=ehead.next;
            ohead=ohead.next;
            ehead.next=ohead.next;
            ehead=ehead.next;
        }
        
        ohead.next=evens;
        return head;
    }
}