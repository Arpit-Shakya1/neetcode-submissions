
//using an Two Pointer
class Solution {
public int trap(int[] height) {
      
    int maxLeft = 0;
    int maxRight = 0;
    int ans = 0;
    int Left = 0;
    int Right = height.length-1;

        while (Left < Right){
        maxLeft = Math.max(maxLeft , height[Left]);
        maxRight = Math.max(maxRight , height[Right]);

        if(maxLeft < maxRight){
            ans += maxLeft - height[Left];
            Left++;
        }else{
            ans += maxRight - height[Right];
            Right--;
        }
    }
    return ans;
}  
    }

