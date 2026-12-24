class Solution {
    public int bulbSwitch(int n) {
        if(n == 0) return 0;
        int result = 0;

        for(int i = 1; i <= n; i++){
            if(i <= n/i){
                result++;
            }else{
                break;
            }
        }

        return result;        
    }
}