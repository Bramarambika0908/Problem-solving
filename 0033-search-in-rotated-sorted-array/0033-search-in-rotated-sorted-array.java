class Solution {
    public int search(int[] nums, int target) {
       int st=0, end= nums.length-1;
       while(st<=end){
        
            int mid =st+(end-st)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[st]<=nums[mid]){ //def sorted left 
             
                 if(nums[st]<= target && target<=nums[mid]){//check tar exist in arr

                    end=mid-1;
                }else{
                    //right 
                    st=mid+1;
                }
            }else{
                //sorted right 
                if(nums[mid]<= target && target<= nums[end]){//right check tar exist
                    st=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
        } 

       return -1;
    }
}