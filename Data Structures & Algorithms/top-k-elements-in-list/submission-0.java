class Solution {
   
public int[] topKFrequent(int[] nums, int k) {

    int min = Integer.MAX_VALUE;
    int max = Integer.MIN_VALUE;

    // Find minimum and maximum
    for(int i = 0; i < nums.length; i++) {
        min = Math.min(min, nums[i]);
        max = Math.max(max, nums[i]);
    }

    // Frequency array
    int[] freq = new int[max - min + 1];

    for(int i = 0; i < nums.length; i++) {
        freq[nums[i] - min]++;
    }

    // Store distinct elements
    int[] elements = new int[max - min + 1];
    int size = 0;

    for(int i = 0; i < freq.length; i++) {
        if(freq[i] > 0) {
            elements[size] = i + min;
            size++;
        }
    }

    // Sort elements by frequency (descending)
    for(int i = 0; i < size - 1; i++) {

        for(int j = 0; j < size - i - 1; j++) {

            if(freq[elements[j] - min] <
               freq[elements[j + 1] - min]) {

                int temp = elements[j];
                elements[j] = elements[j + 1];
                elements[j + 1] = temp;
            }
        }
    }

    // Store top K elements
    int[] ans = new int[k];

    for(int i = 0; i < k; i++) {
        ans[i] = elements[i];
    }

    return ans;
}

}
