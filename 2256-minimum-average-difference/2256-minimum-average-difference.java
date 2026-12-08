class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pSum = new long[n + 1];

        for(int i = 0; i < n; i++) {
            pSum[i + 1] = pSum[i] + nums[i];
        }

        long min = Long.MAX_VALUE;
        int idx = -1;

        for(int i = 0; i < n; i++) {
            long abs = Math.abs((pSum[i + 1] / (i + 1)) - ((n - i - 1) == 0 ? 0 : ((pSum[n] - pSum[i + 1]) / (n - i - 1))));
            
            if(abs < min) {
                min = abs;
                idx = i;
            }
        }

        return idx;
    }
}