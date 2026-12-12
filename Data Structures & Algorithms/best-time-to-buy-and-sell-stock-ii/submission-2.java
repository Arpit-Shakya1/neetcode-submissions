class Solution {
    public int maxProfit(int[] nums) {
      int n = nums.length;
      int Profit = 0;

      for(int i=1; i<n; i++){
        if(nums[i] > nums[i-1]){
            Profit += nums[i]  - nums[i-1];
        }
      }
      return Profit;
    }
}