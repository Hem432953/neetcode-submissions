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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
      ListNode dummy=new ListNode(-1);
      ListNode curr=dummy;
      ListNode curr1=l1;
      ListNode curr2=l2;
      int sum=0;
      int digit=0;
      int carry=0;
      while(curr1!=null||curr2!=null){
        sum=0;
        if(curr1!=null){
            sum=curr1.val+carry;
            curr1=curr1.next;
            carry=0;
        }
        if (curr2!=null){
            sum+=curr2.val+carry;
            curr2=curr2.next;
        }
            digit=sum%10;
            carry=sum/10;
            curr.next=new ListNode(digit);
            curr=curr.next;
      }
        if(carry==1) curr.next=new ListNode(carry);
      return dummy.next;
    }
}
