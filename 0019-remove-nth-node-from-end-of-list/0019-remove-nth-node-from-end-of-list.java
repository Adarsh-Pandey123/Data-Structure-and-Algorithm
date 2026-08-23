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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head.next==null){
            return null;
        }
        ListNode temp=head;
        int l=0;
        while(temp!=null){
            l++;
            temp=temp.next;
        }
        if(l==n){
            return head.next;
        }
        temp=head;
        l=l-n-1;
        while(l-->0){
            temp=temp.next;
        }
        if(temp.next!=null && temp.next.next!=null){
        temp.next=temp.next.next;}
        else{
            temp.next=null;
        }
        return head;
    }
}