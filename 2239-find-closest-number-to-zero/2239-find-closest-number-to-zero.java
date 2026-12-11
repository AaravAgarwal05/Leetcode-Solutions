class Solution {
    public int findClosestNumber(int[] nums) {
        Arrays.sort(nums);
        int min = Integer.MAX_VALUE;
        int value = Integer.MIN_VALUE;

        for(int num : nums) {
            if(Math.abs(0 - num) <= min) {
                min = Math.abs(0 - num);
                value = num;
            }
        }

        return value;
    }
}