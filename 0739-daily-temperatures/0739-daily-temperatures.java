class Solution {
    public int[] dailyTemperatures(int[] arr){
        int n = arr.length;
        int[] ans = new int[n];
        int[] st = new int[n];
        int top=-1;
        for(int i=0;i<n;i++){
            while(top !=-1 && arr[i]>arr[st[top]]){
                int prev = st[top--];
                ans[prev] = i-prev;
            }
            st[++top] = i;
        }
         return ans;
    }
}