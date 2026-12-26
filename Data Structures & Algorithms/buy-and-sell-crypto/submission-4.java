class Solution {
    public int maxProfit(int[] price) {
        int n=price.length;
      
          int []pro=new int[n];
            pro[n-1]=price[n-1];
         for(int i=price.length-2;i>=0;i--){
                pro[i]=Math.max(pro[i+1],price[i]);
         }
         int maxi=0;
         int pree=Integer.MAX_VALUE;
        for(int i=0;i<price.length;i++){

            pree=Math.min(price[i],pree);
           maxi=Math.max(maxi,pro[i]-pree);
        }
        return maxi;
    }
}
