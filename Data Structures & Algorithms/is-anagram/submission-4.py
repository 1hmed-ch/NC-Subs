class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        sList = {}
        tList = {}
        if len(s) != len(t): 
            return False
        print(s[0])
        for i in range(len(s)):
            sList[s[i]] = 1 + sList.get(s[i], 0)
            tList[t[i]] = 1 + tList.get(t[i], 0)
            

        return sList == tList