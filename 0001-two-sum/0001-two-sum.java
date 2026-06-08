class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i=0;i<nums.length;i++){
            int b= target-nums[i];
            for(int j=0;j<nums.length;j++){
                if(b==nums[j] && j!=i){
                    return new int[]{i,j};
                }
            }
        }
    return new int[]{};
    }
}