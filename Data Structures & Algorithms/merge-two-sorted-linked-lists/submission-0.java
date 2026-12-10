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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // If list1 is empty
        if(list1 == null) {
            return list2;
        }
        // If list2 is empty
        if(list2 == null) {
            return list1;
        }
        // Find the first node of the merged list
        ListNode head;
        if(list1.val <= list2.val) {
            head = list1;
            list1 = list1.next;
        }
        else {
            head = list2;
            list2 = list2.next;
        }
        // current points to the last node of our result
        ListNode current = head;
        // Compare both lists
        while(list1 != null && list2 != null) {
            if(list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            }
            else {
                current.next = list2;
                list2 = list2.next;
            }

            current = current.next;
        }
        // Attach whichever list is remaining
        if(list1 != null) {
            current.next = list1;
        }
        else { 
            current.next = list2;
        }
        return head; 
    }
}