

class Solution {
   public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if(n > m) {
            return false;
        }

        // Step 1: Store s1 frequency
        HashMap<Character, Integer> map1 = new HashMap<>();
           for(int i = 0; i < n; i++) {
            char ch = s1.charAt(i);
          map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Generate substrings
           for(int i = 0; i <= m - n; i++) {
             String sub = s2.substring(i, i + n);

            // Step 3: Store substring frequency
            HashMap<Character, Integer> map2 = new HashMap<>();
              for(int j = 0; j < sub.length(); j++) {
               char ch = sub.charAt(j);
               map2.put(ch, map2.getOrDefault(ch, 0) + 1);
            }

            // Step 4: Compare both maps
            if(map1.equals(map2)) {
                return true;
            }
        }

        return false;
    }
}
