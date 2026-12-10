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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0){
            return null;
        }
        PriorityQueue<ListNode> minheap = new PriorityQueue<>((a,b) -> a.val-b.val);
        for(ListNode list : lists){
            minheap.add(list);
        }

        ListNode res = new ListNode(0);
        ListNode curr = res;

        while(!minheap.isEmpty()){
            ListNode topNode = minheap.poll();
            if(topNode==null){
                continue;
            }
            curr.next = new ListNode(topNode.val);
            topNode = topNode.next;
            if(topNode!=null){
                minheap.add(topNode);
            }
            curr = curr.next;
        }
        return res.next;
    }
}
