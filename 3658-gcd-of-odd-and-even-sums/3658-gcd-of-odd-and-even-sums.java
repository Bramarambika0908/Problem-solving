class Solution {
    public int gcdOfOddEvenSums(int n) {
        long sumodd=0;
        long sumeven=0;

        
            for(int i =1;i<=n*2;i++){
                if(i%2==0){
                    sumeven+=i;
                }else{
                sumodd+=i;
                }
            }
        
        int ans= (int)GCD(sumodd,sumeven);
        return ans;
    }
    long GCD(long a,long b){
        if(b==0){
            return a;
        }
        return GCD(b,a%b);

    }
}