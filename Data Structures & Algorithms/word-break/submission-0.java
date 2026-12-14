class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean[] dp = new Boolean[s.length()];

return solve(s, 0, wordDict, dp);
    }
    public boolean solve(String s, int start,
List<String> wordDict, Boolean[] dp) {

// Entire string has been used
if (start == s.length()) {
    return true;
}

// Already calculated
if (dp[start] != null) {
    return dp[start];
}

for (int end = start + 1; end <= s.length(); end++) {

    String word = s.substring(start, end);

    if (wordDict.contains(word)) {

        if (solve(s, end, wordDict, dp)) {
            return dp[start] = true;
        }
    }
}

return dp[start] = false;
}

}
