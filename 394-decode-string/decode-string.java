class Solution {
    public String decodeString(String s) {

        Stack<Integer> num = new Stack<>();
        Stack<String> str  = new Stack<>();

        for(int i = 0;i<s.length();i++){
            char curr = s.charAt(i);
            if(curr >= '0' && curr <= '9'){
                int idx = i+1;
                int ns = curr - '0';
                while(s.charAt(idx) >= '0' && s.charAt(idx) <= '9'){
                    ns = ns*10+(s.charAt(idx++) - '0');
                }
                num.push(ns);
                i=idx-1;
            }else if(curr != ']'){
                str.push(String.valueOf(curr));
            }else{
                String st = "";
                while(!str.isEmpty() && !str.peek().equals("[")){
                    st = str.pop()+st;
                }
                if(!str.isEmpty() && str.peek().equals("[")) str.pop();
                int n = num.pop();
                String stt = "";
                for(int j = 0;j<n;j++){
                    stt = stt+st;
                }
                str.push(stt);
            }
        }

        String ans = "";
        while(!str.isEmpty()){
            ans = str.pop()+ans;
        }

        return ans;
    }
}