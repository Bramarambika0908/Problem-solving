class Solution {
    public boolean checkPerfectNumber(int num) {
        long sum=0;
         for(long i =1;i*i<=num;i++){
            
            if(num%i==0){
                if(num==i){
                    continue;
                }
                sum+=i;

                if(num/i!=i){
                     if(num==num/i){
                continue;
            }
                    sum+=num/i;
                }
            }
         }
         if(sum== num){
            return true;
         }else{
            return false;
         }
    }
}