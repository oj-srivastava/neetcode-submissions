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
        int k = lists.length;
        if (k == 0) return null;
        for(int j=1;j<k;j*=2){
            for(int i=0;i + j < k;i+=2*j){
                lists[i]=merge2Lists(lists[i],lists[i+j]);
            }
        }
        return lists[0];
    }

    public ListNode merge2Lists(ListNode list1, ListNode list2){
        ListNode head = new ListNode();
        ListNode curr = head;

        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                curr.next = list1;
                list1 = list1.next;
            } else {
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }
        curr.next = list1!=null ? list1 : list2;
        return head.next;
    }
}
