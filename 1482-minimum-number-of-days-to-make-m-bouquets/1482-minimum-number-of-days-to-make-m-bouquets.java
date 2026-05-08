class Solution {

    public int calbouquet(int mid,int k,int[] bloomDay){
        int bouqdone=0;
        int flowergot=0;

        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i] <= mid){
                flowergot++;
            }else{
                flowergot=0;
            }
        
            if(flowergot == k){
                bouqdone++;
                flowergot=0;
            }
        }
        return bouqdone;
    }


    public int minDays(int[] bloomDay, int m, int k) {
        int st = 0;
        int end= Arrays.stream(bloomDay).max().getAsInt();
        int result= -1;

        while(st<=end){

            int mid= st+(end-st)/2;

           if(calbouquet(mid,k,bloomDay) >= m){
                result=mid;
                end=mid-1;

           }else{
            st=mid+1;
           }

        }
        return result;
    }
}