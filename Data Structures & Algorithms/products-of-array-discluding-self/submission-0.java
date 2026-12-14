class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
         int [] ans = new int [n];

         ans[0] = 1;

         for (int i = 1; i < n; i++){
            ans[i] = nums[i-1] * ans[i-1];

         }
        int post = 1;
         for (int i = n-2; i >= 0; i--){
            post = nums[i+1] * post;
            ans[i] = ans[i] * post;
         }
        return ans;
    }
}  
