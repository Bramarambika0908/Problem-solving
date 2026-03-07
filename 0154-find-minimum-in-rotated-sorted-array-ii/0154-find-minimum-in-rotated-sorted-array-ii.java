class Solution {
    public int findMin(int[] nums) {
        int st= 0;
        int end=nums.length-1;
         while(st<end){
            int mid= st+(end-st)/2;

            if(nums[st]==nums[mid] && nums[mid]==nums[end]){
                st++;
                end--;
                continue;
            }
            if(nums[mid]>nums[end]){
                st=mid+1;
            }else{
                end=mid;
            }
         }
         return nums[st];
    }
}