//Brute

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int n = nums.length;
        int minLen = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int sum = 0;
          for (int j = i; j < n; j++) {
                sum += nums[j];
              if (sum >= target) {
                  int len = j - i + 1;
                  minLen = Math.min(minLen, len);

                    // No need to check longer subarrays
                    break;
                }
            }
        }
     return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}
