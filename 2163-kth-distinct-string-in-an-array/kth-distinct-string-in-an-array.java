class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        int distinct = 0;
        for(int i = 0; i < n; i++){
            String curr = arr[i];
            int j = 0;
            while(j < n){
                if(i == j){
                    j++;
                    continue;
                }

                if(curr.equals(arr[j])){
                    break;
                }else{
                    j++;
                }
            }

            if(j == n) distinct++;
            if(distinct == k) return curr;
        }

        return "";
    }
}