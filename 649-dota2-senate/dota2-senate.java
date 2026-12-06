class Solution {
    public String predictPartyVictory(String senate) {

        Queue<Integer> rq = new LinkedList<>();
        Queue<Integer> dq = new LinkedList<>();

        for(int i = 0;i<senate.length();i++){
            if(senate.charAt(i) == 'R') rq.add(i);
            else dq.add(i);
        }

        while(!rq.isEmpty() && !dq.isEmpty()){
            int r = rq.remove();
            int d = dq.remove();

            if(r < d) rq.add(r+senate.length());
            else dq.add(d+senate.length());
        }

        if(rq.isEmpty()) return "Dire";
        return "Radiant";

    }
}