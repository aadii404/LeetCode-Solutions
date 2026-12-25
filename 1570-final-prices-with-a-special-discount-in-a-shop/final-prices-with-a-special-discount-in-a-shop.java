// method 1 brute force
// Time	O(n^2)
// Auxiliary Space	O(1)

// class Solution {
//     public int[] finalPrices(int[] prices) {
//         int n = prices.length;
//         int[] pay = new int[n];

//         for(int i = 0; i < n; i++){
//             for(int j = i + 1; j < n; j++){
//                 if(prices[j] <= prices[i]){
//                     pay[i] = prices[i] - prices[j];
//                     break;
//                 }else{
//                     pay[i] = prices[i];
//                 }
//             }
//         }
//         pay[n - 1] = prices[n - 1];
//         return pay;
//     }
// }


// method 2 optimal solution
// using monotonic stack

class Solution {
    public int[] finalPrices(int[] prices) {
        int n = prices.length;
        int[] pay = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i = n - 1; i >= 0; i--){
            int price = prices[i];
            while(!st.isEmpty() && prices[st.peek()] > price){
                st.pop();
            }
            if(st.isEmpty()){
                pay[i] = price;
            }else{
                pay[i] = price - prices[st.peek()];
            }
            st.push(i);
        }

        return pay;
    }
}