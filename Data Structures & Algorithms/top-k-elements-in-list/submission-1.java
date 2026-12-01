    // Hash-Table + Sorting
     
     class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Step 1: Create HashMap
        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 2: Count Frequency
        for(int i = 0; i < nums.length; i++) {

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        // Step 3: Store HashMap keys in ArrayList
        ArrayList<Integer> list = new ArrayList<>(map.keySet());

        // Step 4: Sort according to frequency
        Collections.sort(list, (a, b) ->
            map.get(b) - map.get(a)
        );

        // Step 5: Store Top K elements
        int[] ans = new int[k];

        for(int i = 0; i < k; i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}
