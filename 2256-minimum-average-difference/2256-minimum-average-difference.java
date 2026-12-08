class Solution {
    public int minimumAverageDifference(int[] n) {
        int l = n.length;
        if (l == 1) return 0;
        int x = 0;
        long s = 0;
        for (int i = 0; i < l; i++) s += n[i];
        long ls = n[0];
        long m = Math.abs(ls - (s - ls) / (l - 1));
        for (int i = 1; i < l; i++) {
            ls += n[i];
            long mm;
            if (i != l - 1)
                mm = Math.abs(ls / (i + 1) - (s - ls) / (l - i - 1));
            else
                mm = Math.abs(ls / (i + 1));
            if (mm < m) {
                m = mm;
                x = i;
            }
        }
        return x;
    }
}