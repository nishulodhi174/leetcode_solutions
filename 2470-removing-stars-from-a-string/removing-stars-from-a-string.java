class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder();
        Stack<Character> st = new Stack<>();
        int stc = 0;

        for(int i=s.length()-1;i>=0;i--){
            if(stc == 0 && s.charAt(i) != '*'){
                st.push(s.charAt(i));
            }else if(s.charAt(i) == '*'){
                stc++;
            }else{
                stc--;
            }
        }

        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.toString();
    }
}