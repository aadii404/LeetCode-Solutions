class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < n; i++){
            int curr = s.charAt(i) - 'a';

            if(st.isEmpty()){
                st.push(curr);
            }else if((st.peek() + 1) % 26 == curr || st.peek() == (curr + 1) % 26){
                st.pop();
            }else{
                st.push(curr);
            }
        }

        while(!st.isEmpty()){
            sb.append((char)(st.pop() + 'a'));
        }

        return sb.reverse().toString();
    }
}