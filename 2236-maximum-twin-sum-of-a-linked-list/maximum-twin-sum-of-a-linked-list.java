class Solution {
    public int pairSum(ListNode head) {
        // int max = 0;
        // List<Integer> list = new LinkedList<>();
        // while(head != null){
        //     list.add(head.val);
        //     head = head.next;
        // }
        // while(list.size() > 0){
        //     int f = list.removeFirst();
        //     int l = list.removeLast();
        //     max = Math.max(f+l , max);
        // }
        // return max;



        ListNode fast = head;
        ListNode slow = head;

        while ( fast != null && fast.next != null ){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode prev = null;
        ListNode curr = slow;

        while(curr != null){
            ListNode nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
        }

        int mx = 0;
        while(prev != null){
            int f = head.val;
            int l = prev.val;

            head = head.next;
            prev = prev.next;

            mx= Math.max(f+l,mx);
        }

        return mx;
        
    }
}