class Solution {
    public int secondHighest(String s) {
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(char i = 0; i < s.length(); i++){
            int curr = s.charAt(i) - '0';
            if(curr >= 0 && curr <= 9){
                if(curr > first){
                    second = first;
                    first = curr;
                }else if(curr != first && curr > second){
                    second = curr;
                }
            }
        }

        return second == Integer.MIN_VALUE ? -1 : second;
    }
}