class Solution {
    public int[] asteroidCollision(int[] ast) {
        Stack<Integer> st = new Stack<>();

        for(int curr : ast){
            if(curr > 0) st.push(curr);
            else{
                while(!st.isEmpty() && st.peek() > 0 && st.peek() < Math.abs(curr)){
                    st.pop();
                }
                if(!st.isEmpty() && st.peek() == Math.abs(curr)) st.pop();
                else if(st.isEmpty() || st.peek() < 0) st.push(curr);
            }
        }
        int[] ans = new int[st.size()];
        for(int i = 0; i < st.size(); i++){
            ans[i] = st.get(i);
        }
        return ans;
    }
}
