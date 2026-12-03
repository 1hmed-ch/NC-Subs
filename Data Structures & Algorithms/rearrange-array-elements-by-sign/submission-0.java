class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] res = new int[nums.length];
        int currNeg = 1;
        int currPos = 0;
        int i = 0;
        while(i < nums.length){
            if(nums[i] > 0){
                res[currPos] = nums[i];
                currPos += 2;
            }else{
                res[currNeg] = nums[i];
                currNeg += 2;
            }
            i++;
        }

        return res;
    }
}