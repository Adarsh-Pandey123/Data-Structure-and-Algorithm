/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode fast= head;
        ListNode slow= head;
        int l=0;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast==slow){
                ListNode n=slow;
                do{
                    n=n.next;
                    l++;
                }while(n!=slow);
                break;
            }
        }
        if(l==0){
            return null;
        }
        ListNode s=head;
        ListNode f=head;
        for(int i=0;i<l;i++){
            s=s.next;
        }
        while(s!=f){
            s=s.next;
            f=f.next;
        }
        return s;
    }
}