class Solution {
 public int[] topKFrequent(int[] nums, int k) {


      int n = nums.length;

    int[] unique = new int[n];
    int[] freq = new int[n];

    int size = 0;

    // Step 1: Count frequency
    for (int i = 0; i < n; i++) {

        int count = 0;

        for (int j = 0; j < n; j++) {
            if (nums[i] == nums[j]) {
                count++;
            }
        }

        // Check duplicate
        boolean found = false;

        for (int j = 0; j < size; j++) {
            if (unique[j] == nums[i]) {
                found = true;
                break;
            }
        }

        if (!found) {
            unique[size] = nums[i];
            freq[size] = count;
            size++;
        }
    }

    // Step 2: Find Top K frequent elements
    int[] ans = new int[k];
    boolean[] used = new boolean[size];

    for (int i = 0; i < k; i++) {

        int max = -1;
        int index = -1;

        for (int j = 0; j < size; j++) {
            if (!used[j] && freq[j] > max) {
                max = freq[j];
                index = j;
            }
        }

        ans[i] = unique[index];
        used[index] = true;
    }

    return ans;   
    }
}
