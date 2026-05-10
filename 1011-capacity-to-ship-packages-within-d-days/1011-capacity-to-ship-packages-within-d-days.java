class Solution {

    public int getdays(int mid,int[] weights, int days){
        int weight=0;
        int Days=1;
        for(int we:weights){
            if(weight+we<=mid){
            weight+=we;
            }else{
                Days++;
                weight=we;
            }
           
        }
         return Days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int st= Arrays.stream(weights).max().getAsInt();
        int end=0;
        for(int we:weights){
            end+=we;
        }
        int result=end;

        while(st<=end){

            int mid= st+(end-st)/2;
            int day=getdays(mid,weights,days);

            //if(day==days){
              //  result= mid;
            //}
            if(day<=days){
                result=mid;
                end=mid-1;
            }else{
                st=mid+1;
            }
        }
        return result;
    }
}