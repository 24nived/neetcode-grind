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
    public void reorderList(ListNode head) {

        ListNode midnode = middle(head);
        ListNode nexttomid = midnode.next;
        midnode.next = null;
        ListNode p1 = head;
        ListNode p2 = reverse(nexttomid);
        ListNode p1Next;

        while(p1 !=null && p2 !=null){
            p1Next = p1.next;
            p1.next = p2;
            p1 = p2 ;
            p2 =p1Next;
        }
        
    }

    public ListNode middle(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast.next !=null && fast.next.next !=null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}