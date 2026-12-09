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
    public ListNode deleteMiddle(ListNode head) {

        if(head == null || head.next == null){
            return null;
        }

        ListNode temp = head;

        int size = 0;

        while(temp != null){
            temp = temp.next;
            size++;
        }

        int pos = size/2;
        pos--;
        int counter = 0;
        ListNode curr = head;

        while(counter < pos){
            curr = curr.next;
            counter++;
        }
        System.out.println(counter +" "+pos);

        curr.next = curr.next.next;        

        return head;

    }
}