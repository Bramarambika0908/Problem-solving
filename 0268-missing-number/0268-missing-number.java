class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length+1;
        
        int sum=0;
        int cum=0;

        for(int i=0;i<n;i++){
            sum+=i;
        }

        for(int y:nums){
            cum+=y;
        }
        int miss= sum-cum;
        return miss;
    }
}