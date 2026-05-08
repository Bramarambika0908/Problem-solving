class Solution {
    public int mySqrt(int x) {
       if(x==0){
        return 0;
       }
       int st=1,end=x;
       int result=1;

       while(st<=end){
        int mid= st+(end- st)/2;
        long sqr= (long) mid*mid;

        if(sqr==x){
           return mid;
        }

        if(sqr <=x){
            result = mid;
            st=mid+1;
        }else{
            //sqr>x
            end=mid-1;
        }
       }
       return result;
    }
}