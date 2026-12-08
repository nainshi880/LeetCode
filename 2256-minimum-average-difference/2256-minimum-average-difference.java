class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int ans = 0;
        long sum = 0, l = 0;
        long min = Long.MAX_VALUE;

        for(int x: nums){
            sum += x;
        }

        for(int i=0;i<n;i++){
            l += nums[i];
            long diff = Math.abs(l/(i+1) - (sum-l)/ Math.max(n-i-1, 1));
            if(min>diff){
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}