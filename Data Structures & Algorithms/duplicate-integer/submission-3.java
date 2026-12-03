class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> uniq = new HashSet<>();
        for(int i : nums){
            uniq.add(i);
        }

        return nums.length == uniq.size() ? false : true;
    }
}