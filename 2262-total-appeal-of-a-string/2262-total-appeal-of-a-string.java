
class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];

        // Initially, no character has appeared
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            int prev = last[ch];

            int left = i - prev;
            int right = n - i;

            ans += (long) left * right;

            last[ch] = i;
        }

        return ans;
    }
}
