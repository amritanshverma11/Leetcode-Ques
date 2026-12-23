
class Solution {
    public long appealSum(String s) {

        int n = s.length();
        int[] last = new int[26];

        Arrays.fill(last, -1);

        long ans = 0;
        long sum = 0;

        for (int i = 0; i < n; i++) {

            char c = s.charAt(i);
            int idx = c - 'a';

            sum += i - last[idx];

            ans += sum;

            last[idx] = i;
        }

        return ans;
    }
}
