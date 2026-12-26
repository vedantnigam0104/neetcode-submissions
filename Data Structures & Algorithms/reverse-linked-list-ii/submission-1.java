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
        if(head==null)
            return null;

        if(head.next==null)
            return head;

        if(left>=right)
            return head;

        reverseBetween(head,left+1,right-1);

        int i=1;

        int j=1;

        ListNode curr=head;

        while(i<left)
        {
            curr=curr.next;

            i++;
        }

        ListNode curr2=head;

        while(j<right)
        {
            curr2=curr2.next;

            j++;
        }  

        int temp=curr.val;

        curr.val=curr2.val;

        curr2.val=temp;

        return head;          
    }
}