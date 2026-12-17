class Solution {
    public int trap(int[] height) {
        int lp = 0;
        int rp = height.length-1;
        int maxWater = 0;
        int maxLeft = 0;
        int maxRight = 0;

        while(lp < rp){
            maxLeft = Math.max(maxLeft, height[lp]);
            maxRight = Math.max(maxRight, height[rp]);

            if(maxLeft < maxRight){
                maxWater += maxLeft - height[lp]; 
                lp++;
            }else{
                maxWater += maxRight - height[rp];
                rp--;
            }

        }
        return maxWater;
    }
}
