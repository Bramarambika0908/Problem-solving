class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        
        int sum=n*(n+1)/2;
        int csum=0;

        

        for(int y:nums){
            csum+=y;
        }
        int miss= sum-csum;
        return miss;
    }
}