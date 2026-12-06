class Solution {
    public String predictPartyVictory(String senate) {

        Queue<Integer> rq = new LinkedList<>();
        Queue<Integer> dq = new LinkedList<>();

        for(int i = 0;i<senate.length();i++){
            if(senate.charAt(i) == 'R') rq.offer(i);
            else dq.offer(i);
        }

        while(!rq.isEmpty() && !dq.isEmpty()){
            int r = rq.poll();
            int d = dq.poll();

            if(r < d) rq.offer(r+senate.length());
            else dq.offer(d+senate.length());
        }

        return rq.isEmpty() ? "Dire" : "Radiant";

    }
}