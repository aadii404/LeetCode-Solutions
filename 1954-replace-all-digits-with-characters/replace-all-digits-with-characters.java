class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(i % 2 == 0){
                sb.append(ch);
            }else{
                int curr = s.charAt(i) - '0';
                char repl = sb.charAt(i - 1);
                sb.append((char)(repl + curr));
            }
        }

        return sb.toString();
    }
}