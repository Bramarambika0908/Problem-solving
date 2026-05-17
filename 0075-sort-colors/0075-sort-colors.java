class Solution {
    public void swap(int a, int b,int[]nums){
        int temp=nums[a];
        nums[a]=nums[b];
        nums[b]=temp;
    }
    public void sortColors(int[] nums) {
        int n= nums.length;
        int left=0;
        int right=n-1;
        int mid=0;
        // 0=> o to low
        //1=> low+1 to mid-1
        // 2=> high+1 to n-1
        // mid to high -> unsorted
        while(mid<=right){
            //mid=0
            if(nums[mid]==0){
                swap(left,mid,nums);
                mid++;
                left++;
            }//mid==1
            else
            if(nums[mid]==1){

                mid++;
            }else{
                // for mid =2
                swap(right,mid,nums);
                right--;
            }
        }
        
      
    }
    
}