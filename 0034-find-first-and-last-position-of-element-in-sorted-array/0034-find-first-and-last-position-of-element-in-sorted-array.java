class Solution {
    public int[] searchRange(int[] nums, int target) {
        int fst= firstlower(nums,target);
        int lst=lastupper(nums,target);
        if(fst==nums.length||nums[fst]!=target){
            return new int []{-1,-1};
        }

         return new int[]{fst,lst-1};
    }

    public int firstlower(int[]nums,int target){
    int st=0,end=nums.length-1;
    int fst=nums.length;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(nums[mid]>=target){
                fst=mid;
                //lst=mid-1;
                end=mid-1;
                // return new int[]{srt,ed};
            }else{
                st=mid+1;
            }
         
        }
        return fst;
    }
        public int lastupper(int [] nums,int target){
            int st=0,end=nums.length-1;
            int lst=nums.length;
            while(st<=end){
            int mid=st+(end-st)/2;
                if(nums[mid]>target){
                    //fst=mid;
                lst=mid;
                    end=mid-1;
                // return new int[]{srt,ed};
                }else{
                    st=mid+1;
                }
            }
            return lst;
        }
         
    
}