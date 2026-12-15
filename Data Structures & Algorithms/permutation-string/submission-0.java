

class Solution {
    public boolean checkInclusion(String s1, String s2) {
       int n = s1.length();
        int m = s2.length();
       char[] arr = s1.toCharArray();
        Arrays.sort(arr);

        String target = new String(arr);
         for (int i = 0; i <= m - n; i++) {
           String sub = s2.substring(i, i + n);
           char[] temp = sub.toCharArray();
            Arrays.sort(temp);

            String sortedSub = new String(temp);
              if (target.equals(sortedSub)) {
                return true;
            }
        }
         return false;
    }
}
