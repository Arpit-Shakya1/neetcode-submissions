
class Solution {
    public boolean isPalindrome(String s) {
     StringBuilder sb = new StringBuilder();

        // Step 1: Remove special characters and spaces
        for(int i = 0; i < s.length(); i++) {
           char ch = s.charAt(i);
            if(Character.isLetterOrDigit(ch)) {
            sb.append(Character.toLowerCase(ch));
            }
        }

        // Step 2: Convert StringBuilder into String
        String clean = sb.toString();

        // Step 3: Reverse the string
        String reverse = sb.reverse().toString();

        // Step 4: Compare both strings
        return clean.equals(reverse);
    }
}
