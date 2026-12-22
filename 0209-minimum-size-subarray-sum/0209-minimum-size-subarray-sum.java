class Solution {
    public int minSubArrayLen(int k, int[] nums) {
        int n = nums.length;
        int sum=0;
        int min = Integer.MAX_VALUE;
        int left=0;
        for(int right=0;right<n;right++){
            sum += nums[right];
            while(sum>=k){
                min = Math.min(min,right-left+1);
                sum -= nums[left];
                left++;
            }
        }
        if(min == Integer.MAX_VALUE){
            return 0;
        }else{
            return min;
        }
    }
}