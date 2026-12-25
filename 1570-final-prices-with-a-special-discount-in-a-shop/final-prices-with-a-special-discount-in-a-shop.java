class Solution {
    public int[] finalPrices(int[] prices) {
        int n = prices.length;
        int[] pay = new int[n];

        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                if(prices[j] <= prices[i]){
                    pay[i] = prices[i] - prices[j];
                    break;
                }else{
                    pay[i] = prices[i];
                }
            }
        }
        pay[n - 1] = prices[n - 1];
        return pay;
    }
}