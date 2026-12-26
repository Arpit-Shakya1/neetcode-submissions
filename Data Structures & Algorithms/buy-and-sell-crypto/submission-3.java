class Solution {
    public int maxProfit(int[] price) {
        int n=price.length;
       int []pre=new int[n];
            pre[0]=price[0];
         for(int i=1;i<price.length;i++){
                pre[i]=Math.min(pre[i-1],price[i]);
         }
          int []pro=new int[n];
            pro[n-1]=price[n-1];
         for(int i=price.length-2;i>=0;i--){
                pro[i]=Math.max(pro[i+1],price[i]);
         }
         int maxi=0;
        for(int i=0;i<price.length;i++){
           maxi=Math.max(maxi,pro[i]-pre[i]);
        }
        return maxi;
    }
}
