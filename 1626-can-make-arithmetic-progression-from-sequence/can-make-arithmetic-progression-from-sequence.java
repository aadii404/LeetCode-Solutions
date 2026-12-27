// method 1 using sorting technique 

// class Solution {
//     public boolean canMakeArithmeticProgression(int[] arr) {
//         int n = arr.length;
//         Arrays.sort(arr);
//         int diff = arr[1] - arr[0];

//         for(int i = 0; i < n - 1; i++){
//             if(arr[i + 1] - arr[i] != diff){
//                 return false;
//             }
//         }

//         return true;
//     }
// }

// method 2 using hashset

class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        int n = arr.length;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        HashSet<Integer> set = new HashSet<>();

        for (int val : arr) {
            min = Math.min(min, val);
            max = Math.max(max, val);
            set.add(val);
        }

        if ((max - min) % (n - 1) != 0) {
            return false;
        }

        int diff = (max - min) / (n - 1);

        for (int i = 0; i < n; i++) {
            if (!set.contains(min)) {
                return false;
            }
            min += diff;
        }

        return true;
    }
}