class Solution {
    public int minimumBuckets(String hamsters) {
        char[] c = hamsters.toCharArray();
        int n = c.length, f = 0;

        for (int i = 0; i < n; i++) {
            if (c[i] != 'H') continue;

            if (i + 1 < n && c[i + 1] == '.') {
                f++;
                i += 2;   
            } else if (i > 0 && c[i - 1] == '.') {
                f++;           
            } else {
                return -1;
            }
        }
        return f;
    }
}