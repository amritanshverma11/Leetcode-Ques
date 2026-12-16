class Solution {
    public int longestSubarray(int[] nums) {
        int len = nums.length;
        int[] idxt = new int[len+1];
        int idx = 1;
        for(int i = 1; i < len; i++) {
            if (nums[i-1] > nums[i]) {
                idxt[idx++] = i;
            }
        }
        idxt[idx++] = len;
        
        if (idx == 2) return len;

        int max = 0;
        for(int i = 1; i < idx-1; i++) {
            int pivot = idxt[i];
            if ((pivot+1 == idxt[i+1]) || (nums[pivot-1] <= nums[pivot+1]) || (pivot-1 == idxt[i-1]) || (nums[pivot-2] <= nums[pivot])) {
                max = Math.max(max, idxt[i+1] - idxt[i-1]);
            }
            else {
                max = Math.max(max, idxt[i]-idxt[i-1]+1);
                max = Math.max(max, idxt[i+1]-idxt[i]+1);
            }
        }
        return max;
    }
}