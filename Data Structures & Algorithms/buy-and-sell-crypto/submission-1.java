class Solution {
    public int maxProfit(int[] nums) {
        int n = nums.length;
        int Profit = 0;
        int currPrice = nums[0];

        for(int i=1; i<n; i++){
            if(currPrice < nums[i]){
                int currProfit = nums[i] - currPrice;
                Profit = Math.max(Profit, currProfit);
            }else{
                currPrice = nums[i];
            }
        }
        return Profit;
    }
}
