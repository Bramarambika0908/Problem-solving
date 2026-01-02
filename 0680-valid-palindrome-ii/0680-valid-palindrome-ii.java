class Solution {
    public boolean validPalindrome(String s) {
        
        int strt=0;
        int end= s.length()-1;
        
        while(strt<end){
            if(s.charAt(strt)!=s.charAt(end)){
                return ispalin(s,strt+1,end)||ispalin(s,strt,end-1);
            }
            strt++;
            end--;
        }
        return true;
    }
    public boolean ispalin(String s,int strt,int end){
        while(strt<end){
            if(s.charAt(end)!=s.charAt(strt)){
                return false;
            }
            strt++;
            end--;

        }
        return true;
    }
}