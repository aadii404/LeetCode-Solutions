//method 1 brute force
// tc O(n^2) sc = O(1)

// class Solution {
//     public String kthDistinct(String[] arr, int k) {
//         int n = arr.length;
//         int distinct = 0;
//         for(int i = 0; i < n; i++){
//             String curr = arr[i];
//             int j = 0;
//             while(j < n){
//                 if(i == j){
//                     j++;
//                     continue;
//                 }

//                 if(curr.equals(arr[j])){
//                     break;
//                 }else{
//                     j++;
//                 }
//             }

//             if(j == n) distinct++;
//             if(distinct == k) return curr;
//         }

//         return "";
//     }
// }


// method 2 optimal
// tc = O(n) sc = O(n)
class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        HashSet<String> all = new HashSet<>();
        HashSet<String> set = new HashSet<>();

        for(String curr : arr){
            
            if(set.contains(curr)){
                set.remove(curr);
            }else if(all.contains(curr)){
                continue;
            }else{
                set.add(curr);
            }

            all.add(curr);
        }

        int distinct = 0;
        for(int i = 0; i < n; i++){
            String curr = arr[i];
            if(set.contains(curr)){
                distinct++;
            }

            if(distinct == k) return curr;
        }

        return "";
    }
}