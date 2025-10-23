class Solution {
    public boolean isPalindrome(int x) {
        int N=x;
        if(N<0){
            return false;
        }
        long rev=0;
        while(N!=0){

            rev=rev*10+N%10;
            N=N/10;
            if(rev> Integer.MAX_VALUE|| rev<Integer.MIN_VALUE){
                return false;
            }
        }
         return rev==x;
    }
}