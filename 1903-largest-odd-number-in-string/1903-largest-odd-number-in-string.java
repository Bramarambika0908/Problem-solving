class Solution {
    public String largestOddNumber(String num) {
        int len = num.length() , i = len-1;

        while(i>-1){
            if(num.charAt(i)%2 !=0){
                return num.substring(0,i+1);
            }
            
            i--;   
        }
        return "";
    }
}