class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] res = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            res[i] = nums[i]*nums[i];
        }
        System.out.print(Arrays.toString(res));
        Arrays.sort(res);
        return res;
    }
}