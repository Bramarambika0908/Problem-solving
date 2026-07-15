class Solution {
    public int maxSubArray(int[] nums) {
        int sum=0;
        int maxi=Integer.MIN_VALUE;

       // int strt = 0;
        //int maxsum = nums[0];
        for(int i=0;i<nums.length;i++){
            //if(sum==0){
              //  strt=i;
            //}
            sum+=nums[i];

             if(sum >maxi){
                maxi = sum;
             }

             if(sum<0){
                sum=0;
             }
           
        }
        return maxi;
    }
}