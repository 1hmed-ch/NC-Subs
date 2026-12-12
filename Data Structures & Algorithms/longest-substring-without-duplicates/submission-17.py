class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        seen = set()
        l, r, count, res = 0, 0, 0, 0
        while r < len(s):
            if s[r] in seen:
                seen.remove(s[l]);
                res = max(res, count)
                if count > 0 :
                    count -= 1
                l += 1
            else : 
                seen.add(s[r])
                count += 1
                r += 1
        res = max(res, count)
        return res

