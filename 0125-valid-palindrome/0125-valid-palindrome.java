class Solution {
    public boolean isPalindrome(String s) {
         String lowerstr= s.toLowerCase();
         String S="";
         for(int i=0;i<lowerstr.length();i++){
            if(Character.isLetterOrDigit(lowerstr.charAt(i))){
                S+=lowerstr.charAt(i);
            }
         }
        int strt=0;
        int end= S.length()-1;
       
        
    
       return ispalin(S,strt,end);
        
    }
    public boolean ispalin(String S,int strt, int end){
        
         if(S.isEmpty()|| strt>=end){
            return true;
        }
        
       
            if(S.charAt(strt)!=S.charAt(end)){
              
                return false;
            }
        
        return ispalin(S,strt+1,end-1);
    }
}