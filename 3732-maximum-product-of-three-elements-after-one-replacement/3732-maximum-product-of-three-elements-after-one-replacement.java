import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long maxVal = 100000;
        long minVal = -100000;
        long p1 = (long) nums[n - 1] * nums[n - 2];
        long p2 = (long) nums[0] * nums[1];
        long p3 = (long) nums[0] * nums[n - 1];
        long ans = Math.max(p1 * maxVal, p1 * minVal);
        ans = Math.max(ans, Math.max(p2 * maxVal, p2 * minVal));
        ans = Math.max(ans, Math.max(p3 * maxVal, p3 * minVal));
        if (n >= 4) {
            long c1 = (long) nums[n - 1] * nums[n - 2] * nums[n - 3];
            long c2 = (long) nums[0] * nums[1] * nums[n - 1];
            ans = Math.max(ans, Math.max(c1, c2));
        }
        return ans;
    }
}