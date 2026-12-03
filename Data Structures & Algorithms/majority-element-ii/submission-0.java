


class Solution {
    public List<Integer> majorityElement(int[] nums) {
     HashMap<Integer, Integer> map = new HashMap<>();
      List<Integer> ans = new ArrayList<>();
           int n = nums.length;

        // Count frequency
        for (int i = 0; i < n; i++) {
         map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

       

        // Check majority elements
        for (int key : map.keySet()) {
           if (map.get(key) > n / 3) {
                ans.add(key);
            }
        }

        return ans;
    }
}
