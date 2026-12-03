
// Solve using an Hash-Table

class Solution {
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        // Step 1: Store all positive numbers
        for (int num : nums) {
            if (num > 0) {
                set.add(num);
            }
        }

        // Step 2: Check smallest missing positive
        for (int i = 1; i <= nums.length + 1; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }

        return -1;
    }
}
