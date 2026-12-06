class Solution {
    public String predictPartyVictory(String senate) {
        return help(senate.toCharArray(),0);
    }

    //vote is a balancer, if positive -> R has advantage, else D has
    //r, d count senator can join next round
    private String help(char[] arr, int vote){
        int r = 0;
        int d = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] == '0') continue;

            if(arr[i] == 'R'){
                if(vote >= 0) r++;
                else arr[i] = '0';
                vote++;
            }
            else{
                if(vote <= 0) d++;
                else arr[i] = '0';
                vote--;
            }
        }
        if(r == 0) return "Dire";
        if(d == 0) return "Radiant";

        return help(arr, vote);
    }
}