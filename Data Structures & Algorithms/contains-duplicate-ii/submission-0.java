
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
     HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            // Check duplicate
            if (set.contains(nums[i])) {
                return true;
            }

            // Add current element
            set.add(nums[i]);

            // Maintain window size
            if (set.size() > k) {
                set.remove(nums[i - k]);
            }
        }

        return false;
    }
}
