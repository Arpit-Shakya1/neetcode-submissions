class Solution {
    public int maxArea(int[] heights) {
        
         int lp = 0;
        int rp = heights.length-1;
        int MaxWater = 0;
        while(lp<rp){
            int W = rp-lp;
            int ht = Math.min(heights[lp], heights[rp] );
            int currWater = W*ht;
            MaxWater = Math.max(MaxWater, currWater);

            if(heights[lp] < heights[rp]){
                lp++;
            }
            else{
                rp--;
            }
        }
        return MaxWater;
    }
}
