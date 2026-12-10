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
        if(head == null)return null;
        ListNode sizer= head;
        int size = 0;
        while(sizer!=null){
            sizer = sizer.next;
            size++;
        }

        if(size<k){
            return head;
        }
        
        int count = 0;
        ListNode curr = head;
        ListNode prev = null;
        while(count < k && curr!=null){
            ListNode nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
            count++;
        }

        ListNode pointer = prev;
        while(pointer.next!=null){
            pointer = pointer.next;
        }

        pointer.next = reverseKGroup(curr,k);

        return prev;

        
    }
}
