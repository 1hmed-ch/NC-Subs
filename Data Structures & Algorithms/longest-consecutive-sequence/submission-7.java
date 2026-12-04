class Solution {
    // [2,3,4,4,5,10,20]
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;
        Arrays.sort(nums);
        int count = 1;
        int res = 0;
        for(int i = 1; i < nums.length; i++){
            if(nums[i] - nums[i - 1] == 1){
                count++;
            } else if(nums[i] - nums[i - 1] == 0){
                continue;
            } else{
                res = Math.max(res, count);
                count = 1;
            }
        }

        return Math.max(res, count);
    }
}
