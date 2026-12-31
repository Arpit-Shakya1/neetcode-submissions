class Solution {

    public boolean isPossible(int []weights,int mid,int days){
int d=1;
int sum=0;
        for(int i=0;i<weights.length;i++){
            if(weights[i]+sum<=mid){
                sum+=weights[i];
            }else{
                sum=weights[i];
                d++;
            }
        }
        if(days>=d){
            return true;
        }else{
            return false;
        }
    }
        public int shipWithinDays(int[] weights, int days) {
         int n = weights.length;

         //Search  Space
         int low =0;
         int high = 0;
         for(int i=0; i<n; i++){
             low = Math.max(low, weights[i]);
             high += weights[i];
         }
int ans=0;
         // Binary Search
         while(low <= high){
         int mid = low + (high - low)/2;
         if(isPossible(weights,mid,days)){
            ans=mid;
            high=mid-1;
         }else{
            low=mid+1;
         }
        
    } 
    return ans ;
    
    
    
    }}
