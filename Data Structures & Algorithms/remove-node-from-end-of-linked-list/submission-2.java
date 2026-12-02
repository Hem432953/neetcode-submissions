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
            if(head==null) return null;
            if(head.next==null) return null;
            ListNode dummy=new ListNode(-1);
            dummy.next=head;
            ListNode prev=dummy;
            ListNode curr=head;
            int length=0;
            while(curr!=null){
                length++;
                curr=curr.next;
            }
            curr=head;
        int count=0;
        while(count<length-n){
            prev=prev.next;
            curr=curr.next;
            count++;
        }
        prev.next=curr.next;
        return dummy.next;
    }
}
