class Solution {
    // s="pwwkew"
    // {p, w, }
    // count = 1 ; res = 2
    public int lengthOfLongestSubstring(String s) {
        Set<Character> lastSeen = new HashSet<>();
        int left = 0;
        int right = 0;
        int count = 0;
        int res = 0;

        while(right < s.length()){
            if(!lastSeen.contains(s.charAt(right))){
                lastSeen.add(s.charAt(right));
                count++;
                right++;
            } else {
                lastSeen.remove(s.charAt(left));
                res = Math.max(res, count);
                if(count > 0) count--;
                left++;
            }
        }

        return Math.max(res, count);
    }
}
