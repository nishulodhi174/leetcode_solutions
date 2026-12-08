class Solution {
    public int pairSum(ListNode head) {
        int max = 0;

        List<Integer> list = new LinkedList<>();

        while(head != null){
            list.add(head.val);
            head = head.next;
        }

        while(list.size() > 0){
            int f = list.removeFirst();
            int l = list.removeLast();

            max = Math.max(f+l , max);
        }

        return max;
        
    }
}