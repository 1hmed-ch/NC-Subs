class Solution {
    // [-4,-1,-1,0,1,2]
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);

        for(int i = 0; i < n; i++){
            if(nums[i] > 0) break;
            int left = i + 1;
            int right = n - 1;

            if(i > 0 && nums[i] == nums[i - 1]) continue;
            while(left < right){
                if(nums[i] + nums[left] + nums[right] < 0){
                    left++;
                } else if(nums[i] + nums[left] + nums[right] > 0){
                    right--;
                } else {
                    res.add(List.of(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    
                    while(left < right && nums[left] == nums[left - 1]) left++;
                    //while(left < right && nums[right] == nums[right + 1]) right--;
                }
            }
        }

        return res;
    }
}
