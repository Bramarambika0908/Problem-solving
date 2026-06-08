class Solution {
    public int[] rearrangeArray(int[] nums) {
        //int count=0;
        int n=nums.length;
        int neg_inx=1;
        int pos_inx=0;

        int [] temp= new int [n];

        
       for(int i=0;i<n;i++){
            if(nums[i]>0){
                temp[pos_inx]=nums[i];
                pos_inx+=2;
            }else{
                temp[neg_inx]=nums[i];
                neg_inx+=2;
            }
            
        }
        return temp;
    }
}