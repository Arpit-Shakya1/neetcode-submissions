class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        List<String> keys = new ArrayList<>();

        for(int i=0; i< strs.length; i++){
            char[] ch = strs[i].toCharArray();

            Arrays.sort(ch);
            String sorted = new String(ch);

            int index = -1;
            for(int j=0; j<keys.size(); j++){
                if(keys.get(j).equals(sorted)){
                    index = j;
                    break;
                }
            }

            if(index == -1){
                keys.add(sorted);
                List<String> temp = new ArrayList<>();
                temp.add(strs[i]);
                ans.add(temp);
            }else{
                ans.get(index).add(strs[i]);
            }
        }

        return ans;
    }
}
