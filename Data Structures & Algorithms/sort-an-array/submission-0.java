// Counting Sort
class Solution {
    public int[] sortArray(int[] nums) {
        

     int n = nums.length;
     int min = Integer.MAX_VALUE;
    int max = Integer.MIN_VALUE;

    // Find minimum and maximum
    for(int i = 0; i < n; i++) {
        min = Math.min(min, nums[i]);
        max = Math.max(max, nums[i]);
    }

    // Create frequency array
    int[] count = new int[max - min + 1];

    // Count frequency
    for(int i = 0; i < n; i++) {
        count[nums[i] - min]++;
    }

    // Copy elements into original array
    int j = 0;

    for(int i = 0; i < count.length; i++) {

        while(count[i] > 0) {
            nums[j] = i + min;
            j++;
            count[i]--;
        }
    }

    return nums;
}
 }
