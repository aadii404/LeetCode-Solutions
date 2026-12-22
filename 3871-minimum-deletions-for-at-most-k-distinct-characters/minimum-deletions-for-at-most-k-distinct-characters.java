class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            int curr = s.charAt(i) - 'a';
            freq[curr]++;
        }

        Arrays.sort(freq);
        int ans = 0;

        for (int i = 25; i >= 0; i--) {

            if(k != 0){
                k--;
                continue;
            }else{
                ans += freq[i];
            }
        }

        return ans;
    }
}