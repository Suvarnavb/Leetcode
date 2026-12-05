
class Solution {
    public String removeDuplicateLetters(String s) {

        String ans = "";

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Check duplicate
            if (ans.indexOf(ch) == -1) {

                // Remove bigger characters if they appear again
                while (ans.length() > 0 &&
                       ans.charAt(ans.length() - 1) > ch &&
                       s.indexOf(ans.charAt(ans.length() - 1), i + 1) != -1) {

                    ans = ans.substring(0, ans.length() - 1);
                }

                ans = ans + ch;
            }
        }

        return ans;
    }
}
