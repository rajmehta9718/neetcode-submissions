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
        if(head==null)return null;
        ListNode fast = head;
        int k = n;
        while(k>0){
            fast = fast.next;
            k--;
        }
        
        ListNode dummyslow = new ListNode(0);
        dummyslow.next = head;
        ListNode slow = dummyslow;

        while(fast!=null){
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;
        return dummyslow.next;
    }
}


