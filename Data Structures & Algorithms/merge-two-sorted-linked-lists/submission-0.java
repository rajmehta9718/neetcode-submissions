class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode pointer1 = list1;
        ListNode pointer2 = list2;

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while(pointer1!=null && pointer2!=null){
        	if(pointer1.val<=pointer2.val){
        		curr.next = new ListNode(pointer1.val);
        		pointer1 = pointer1.next;
        	}else{
        		curr.next = new ListNode(pointer2.val);
        		pointer2 = pointer2.next;
        	}
        	curr = curr.next;
        }

        while(pointer1!=null){
        	curr.next = new ListNode(pointer1.val);
        	pointer1 = pointer1.next;
        	curr = curr.next;
        }

         while(pointer2!=null){
        	curr.next = new ListNode(pointer2.val);
        	pointer2 = pointer2.next;
        	curr = curr.next;
        }

        return dummy.next;
    }
}