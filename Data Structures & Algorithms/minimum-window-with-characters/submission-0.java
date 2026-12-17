
class Solution {
    public String minWindow(String s, String t) {
       if (s.length() < t.length()) {
            return "";
        }
         int[] freq = new int[128];

        // Store frequency of characters in t
        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i)]++;
        }

        int left = 0;
        int right = 0;
        int count = t.length();
        int minLen = Integer.MAX_VALUE;
        int startIndex = 0;
        while (right < s.length()) {
          char ch = s.charAt(right);

            // Character required hai toh count decrease hoga
            if (freq[ch] > 0) {
                count--;
            }
              freq[ch]--;

            // Jab saare required characters mil jaayein
            while (count == 0) {

                // Minimum window update karo
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    startIndex = left;
                }

                char leftChar = s.charAt(left);
                freq[leftChar]++;

                // Required character window se remove hua
                if (freq[leftChar] > 0) {
                    count++;
                }

                left++;
            }

            right++;
        }

        if (minLen == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(startIndex, startIndex + minLen);
    }
}
