class Solution {
    public int maxProfit(int[] nums) {
        int n = nums.length;
        int currPrice = nums[0];
        int Profit = 0;

        for(int i=1; i<n; i++){
            int currProfit = 0;
            if(currPrice < nums[i]){
               currProfit = nums[i] - currPrice;
               Profit = Math.max(currProfit , Profit);
            }else{
                currPrice = nums[i];
            }
        }
        return Profit;
    }
}
