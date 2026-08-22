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
    public void reorderList(ListNode head) {
        ListNode head1=head;
        ListNode mid=middleNode(head);
        ListNode head2=reverseList(mid);

        while(head1!=null && head2!=null){

        ListNode temp=head1.next;
        head1.next=head2;
        head1=temp;

        temp=head2.next;
        head2.next=head1;
        head2=temp;
        }
        if(head1!=null){
            head1.next=null;
        }
    
    }
    public ListNode middleNode(ListNode head) {
        ListNode fast= head;
        ListNode slow= head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }
    public ListNode reverseList(ListNode head) {
        if(head==null){
            return head;
        }
        ListNode prev=null;
        ListNode present=head;
        ListNode fnext=present.next;
        while(present!=null){
            present.next=prev;
            prev=present;
            present=fnext;
            if(fnext!=null){
                fnext=fnext.next;
            }
        }
        return prev;
    }
}