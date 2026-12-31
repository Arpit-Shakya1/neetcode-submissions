class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length;
        int low = 0;
        int high = 0;
        // Search Space
        for(int i=0; i<n; i++){
         low = Math.max(low, weights[i]);
         high += weights[i];
        }

        // Binary Search
        while(low < high){
            int mid = low + (high - low)/2;
            int requiredDay = 1;
            int currentWeight = 0;

            // Gready Approach
            for(int i=0; i<n; i++){
                if(currentWeight + weights[i] <= mid){
                    currentWeight += weights[i]; 
                }
                else{
                    requiredDay++;
                    currentWeight = weights[i];
                }
            }
            if(requiredDay <= days){
                high = mid;
            }
            else{
                low = mid + 1;
            }
        }
        return low;
    }
}