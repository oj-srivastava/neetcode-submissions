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
        ListNode start = head, tail = head;
        int remains = 0;
        ListNode end = start;
        while(end!=null){
            end=end.next;
            remains++;
        }
        if(remains<k){
            return start;
        }
        start = reverseLinkedList(start, k);
        remains = remains - k;
        while(remains>=k){
            ListNode newTail = tail.next;
            tail.next = reverseLinkedList(tail.next,k);
            tail = newTail;
            remains = remains-k;
        }
        return start;
    }

    public ListNode reverseLinkedList(ListNode head, int k){
        ListNode back = null;
        ListNode mid = head;
        ListNode front = null;
        
        while(mid!=null && k>0){
            front = mid.next;
            mid.next = back;
            back = mid;
            mid = front;
            k--;
        }
        head.next = mid;
        return back;
    }
}
