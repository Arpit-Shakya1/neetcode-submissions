class Solution {
    public int numRescueBoats(int[] nums, int limit) {
        int left = 0;
        int right = nums.length-1;
        int boat = 0;
        Arrays.sort(nums);

        while(left <= right){
            if(nums[left] + nums[right] <= limit){
                left++;
            }
            right--;
            boat++;
        }
        return boat;
    }
}