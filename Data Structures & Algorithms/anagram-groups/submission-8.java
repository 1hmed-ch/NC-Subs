class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> gAnagrams = new HashMap<>();
        List<List<String>> res = new ArrayList<>();

        for(String s : strs){
            int[] freq = new int[26];
            for(int i = 0; i < s.length(); i++){
                freq[s.charAt(i) - 'a']++;
            }
            String freqKey = Arrays.toString(freq);
            gAnagrams.computeIfAbsent(freqKey, k -> new ArrayList<>()).add(s);
        }

        for(List<String> list : gAnagrams.values()){
            res.add(list);
        }

        return res;
    }
}
