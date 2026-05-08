class Solution {
    public int sumele(int mid, int[] nums,int threshold){

        int sum=0;
        for(int i=0;i<nums.length;i++){
            int round=(int) Math.ceil( (double)nums[i]/mid);
            sum+=round;
          
           
        }
        return sum;
       // if(sum<=threshold){
         //       return 1;
           // }else{
             //   return 0;
            //}
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int st=1;
        int end= Arrays.stream(nums).max().getAsInt();
        //int end= max;
         int result=end;
         while(st<=end){
            int mid= st+(end-st)/2;

            int sum= sumele(mid,nums,threshold);

            if(sum<=threshold){
                result=mid;
               //st=mid+1;
               end=mid-1;

            }else{
                //end=mid-1;
                st=mid+1;
            }
         }
         return result;

    }
}