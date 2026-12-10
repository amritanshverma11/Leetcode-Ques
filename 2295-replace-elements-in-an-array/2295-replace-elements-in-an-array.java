class Solution {
    public int[] arrayChange(int[] n, int[][] o) {
        Map<Integer, Integer> idx = new HashMap<>();
        for (int i = 0; i < n.length; i++)
            idx.put(n[i], i);

        for (int[] op : o) {
            int i = idx.remove(op[0]);  
            n[i] = op[1];
            idx.put(op[1], i);
        }
        return n;
    }
}