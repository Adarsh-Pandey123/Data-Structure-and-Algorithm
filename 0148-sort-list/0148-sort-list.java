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
    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode mid=middleNode(head);
        ListNode left=sortList(head);
        ListNode right=sortList(mid);

        return mergeTwoLists(left,right);
    }
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head=new ListNode();
        ListNode ans=head;
        while(list1!=null && list2!=null){
            if(list1.val<list2.val){
                ans.next=list1;
                list1=list1.next;
                ans=ans.next;
            }
            else{
                ans.next=list2;
                list2=list2.next;
                ans=ans.next;
            }
            
        }
        ans.next=(list1!=null)?list1:list2;
        return head.next;
    }
    public ListNode middleNode(ListNode head) {
        ListNode midp=null;
        ListNode fast=head;
        while(head!=null && head.next!=null){
            midp=(midp==null)?head:midp.next;
            head=head.next.next;
        }
        ListNode mid=midp.next;
        midp.next=null;
        return mid;
    }
}