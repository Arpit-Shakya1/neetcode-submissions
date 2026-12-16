class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int target=0;
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
Arrays.sort(nums);
        for(int k=0; k<n-2; k++){
            int i=k+1;
            int j=n-1;
              if(k>0&&nums[k-1]==nums[k]){
                    continue;
             }
            while(i<j){

  if(nums[i]+nums[j]+nums[k] == target){
    ArrayList<Integer>arr=new ArrayList<>();
      arr.add(nums[k]);
    arr.add(nums[i]);
    arr.add(nums[j]);
  
    // System.out.print(arr);
                   ans.add(arr);
                   i++;
                   j--;
                   while(i < j&&nums[i] ==nums[i-1]){
                    i++;
                   }
                     while(i < j &&nums[j]==nums[j+1]){
                    j--;
                   }

                   
                    }else if(nums[i]+nums[j]+nums[k]<target){
i++;

                    }else{
                        j--;
                    }


            }
           
                  
               
            
        }
         return ans;
    }
}
