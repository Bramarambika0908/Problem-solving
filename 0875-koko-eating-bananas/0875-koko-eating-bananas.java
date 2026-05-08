class Solution {

    public long hrstotal(int mid, int[] piles){
        long totalhrs= 0;
        for(int pil:piles){
            totalhrs+=(pil + mid - 1) / mid;
        }
        return totalhrs;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int st = 1;
        int end=Arrays.stream(piles).max().getAsInt();
        int result=end;

        while(st<=end){

            int mid= st+(end-st)/2;
            long hrs= hrstotal(mid,piles);
            if(hrs<= h){
                result=mid;
                end=mid-1;
            }else{
                st=mid+1;
            }
        }
        return result;
    }
}